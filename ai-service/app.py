# app.py — 운동 루틴 보존 + 목표별 차별화 + lifestyle + walking
import os, json, re, sqlite3, datetime
from typing import Any, Dict, List
from flask import Flask, request, jsonify, make_response, send_from_directory
from flask_cors import CORS
from dotenv import load_dotenv
from openai import OpenAI
from sqlalchemy import create_engine, text

load_dotenv()

OPENAI_API_KEY = os.getenv("OPENAI_API_KEY", "")
MODEL_NAME     = os.getenv("MODEL_NAME", "gpt-4o-mini")
DB_URL         = os.getenv("DB_URL", "sqlite:///logs.db")
PORT           = int(os.getenv("PORT", "5001"))
DEBUG          = os.getenv("DEBUG", "1") in ("1","true","True")

print("OPENAI_API_KEY:", OPENAI_API_KEY)


if not OPENAI_API_KEY:
    raise RuntimeError("OPENAI_API_KEY가 비어 있습니다. .env 파일을 확인해주세요.")

client = OpenAI(api_key=OPENAI_API_KEY)

app = Flask(__name__, static_folder='static', static_url_path='')
app.config['JSON_AS_ASCII'] = False
CORS(app, resources={r"/*": {"origins": "*"}})

engine = create_engine(DB_URL, pool_pre_ping=True, pool_recycle=1800)


# -------------------------------------------------------------------------
# 1) 템플릿 (format 제거 → replace 방식 사용)
# -------------------------------------------------------------------------
USER_RULES_TEMPLATE = """
다음 사용자의 정보를 바탕으로 1주일 운동 루틴, 식단, 생활 습관, 걷기 계획을 추천해줘.

[사용자 정보]
- 나이: {age}세
- 성별: {gender}
- 키: {height_cm}cm
- 몸무게: {weight_kg}kg
- 목표: {goal}
- 주간 운동 빈도: 주 {days}회
- 1회 운동 시간: {minutes}분

[출력(JSON 꼭 지켜야 함)]
{
  "workout": [
    {
      "day": "월",
      "warmup": "준비운동 설명",
      "main": [
        {"exercise": "스쿼트", "sets": 3, "reps": "10~12", "rest": "60s"}
      ],
      "cooldown": "스트레칭 5분"
    }
  ],
  "diet": {
    "breakfast": "예시 아침",
    "lunch": "예시 점심",
    "dinner": "예시 저녁",
    "snack": "간식 예시",
    "total_kcal": 1800
  },
  "lifestyle": "생활 습관 설명",
  "walking": "걷기 권장 설명"
}

[조건]
- JSON만 출력 (설명 문장 X)
- 운동 루틴은 요일별 하나씩
- 생활 습관(lifestyle)과 걷기(walking)은 반드시 포함
"""


# -------------------------------------------------------------------------
# 2) JSON 정리 유틸
# -------------------------------------------------------------------------
def _clean_json_text(text: str) -> str:
    m = re.search(r"```json(.*?)```", text, re.S)
    if m:
        return m.group(1).strip()

    m = re.search(r"```(.*?)```", text, re.S)
    if m:
        return m.group(1).strip()

    start = text.find("{")
    end   = text.rfind("}")
    if start != -1 and end != -1:
        return text[start:end+1]

    return text


def normalize_ai_payload(parsed: Dict[str, Any], goal: str) -> Dict[str, Any]:
    trace_id = datetime.datetime.now().strftime("%Y%m%d%H%M%S%f")

    workout = parsed.get("workout", [])
    diet_obj = parsed.get("diet", {})
    lifestyle = parsed.get("lifestyle", "")
    walking   = parsed.get("walking", "")

    # 요약 문자열 생성
    exer_summary = "주간 운동 루틴 제공됨"
    diet_summary = "식단 정보 제공됨"

    if isinstance(workout, list) and len(workout) > 0:
        days = []
        for w in workout:
            d = w.get("day")
            if d:
                days.append(d)
        days = list(dict.fromkeys(days))
        exer_summary = f"주 {len(days)}회({', '.join(days)}) 운동 루틴"

    if diet_obj:
        bf = diet_obj.get("breakfast","")
        lu = diet_obj.get("lunch","")
        dn = diet_obj.get("dinner","")
        sn = diet_obj.get("snack","")
        kcal = diet_obj.get("total_kcal")
        diet_summary = f"아침:{bf} / 점심:{lu} / 저녁:{dn} / 간식:{sn}"
        if kcal:
            diet_summary += f" (총 {kcal}kcal)"

    return {
        "trace_id": trace_id,
        "exercise": exer_summary,
        "diet": diet_summary,
        "diet_detail": diet_obj,
        "lifestyle": lifestyle,
        "walking": walking,
        "workout": workout,
    }


# -------------------------------------------------------------------------
# 3) API 핸들러
# -------------------------------------------------------------------------
def _handle_recommend():
    body = request.get_json(force=True)

    required = ["age","gender","height","weight","goal"]
    miss = [k for k in required if body.get(k) in (None, "")]
    if miss:
        return jsonify({"error":"필수값 누락", "missing": miss}), 400

    age     = str(body["age"])
    gender  = str(body["gender"])
    height  = str(body["height"])
    weight  = str(body["weight"])
    goal    = str(body["goal"])
    days    = str(body.get("days",3))
    minutes = str(body.get("minutes",45))

    # 🔥 .format() 제거 — 안전한 replace 치환 방식
    user_prompt = (
        USER_RULES_TEMPLATE
        .replace("{age}", age)
        .replace("{gender}", gender)
        .replace("{height_cm}", height)
        .replace("{weight_kg}", weight)
        .replace("{goal}", goal)
        .replace("{days}", days)
        .replace("{minutes}", minutes)
    )

    # 🔥 OpenAI 실제 호출
    try:
        comp = client.chat.completions.create(
            model=MODEL_NAME,
            response_format={"type":"json_object"},
            temperature=0.3,
            messages=[
                {"role":"system","content":"JSON만 출력"},
                {"role":"user","content": user_prompt}
            ]
        )
        raw = comp.choices[0].message.content
    except Exception as e:
        return jsonify({"message":"OpenAI 호출 실패", "detail":str(e)}), 502

    try:
        parsed = json.loads(raw)
    except:
        parsed = json.loads(_clean_json_text(raw))

    fixed = normalize_ai_payload(parsed, goal)
    return jsonify(fixed)


# -------------------------------------------------------------------------
# 4) 엔드포인트
# -------------------------------------------------------------------------
@app.post("/api/ai/recommend")
def recommend_alias():
    return _handle_recommend()


@app.get("/health")
def health():
    return jsonify({"status":"ok", "ts": datetime.datetime.now().isoformat()})


if __name__ == "__main__":
    print(f"[INFO] Flask running on http://0.0.0.0:{PORT} (debug={DEBUG})")
    app.run(host="0.0.0.0", port=PORT, debug=DEBUG)

