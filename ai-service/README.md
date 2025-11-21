
# Flask + 추천 엔진 API (openAI_API) 서버

/** 목표 **/
- 사용자 정보 (나이, 성별, 신장, 체중, 목표)을 입력하면 한 주별 운동·식단 추천을 JSON으로 반환하는 Flask 기반 API입니다.
- `POST /recommend` 요청하면, openAI모델이 JSON 형식으로 추천 결과를 생성합나다.

## 0) 폴더 구조
```
ai-server/
 ├─ app.py
 ├─ requirements.txt
 ├─ .env           # (openAI_API 실제 키/설정)
 ├─ .env.example   # 환경변수 템플릿 (키/URL 등)
 ├─ .gitignore
 ├─ logs.db        # (선택) 로그/DB 파일
 └─ static/        # (선택) 정적 파일 폴더
 
```

## 1) 가상환경 생성
### macOS / Linux
```bash
cd ai-server
python3 -m venv .venv
source .venv/bin/activate         

```
### Windows (PowerShell)
```powershell
python -m venv .venv
.\.venv\Scripts\Activate.ps1        # (Windows는 venv\Scripts\activate)
```

## 2) 패키지 설치
```bash
pip install -r requirements.txt
```

## 3) 환경 변수 설정
+ .env 파일 만들기/ .env.example을 복사하여 .env로 저장 후 자신의 OpenAI API 키를 입력

```
OPENAI_API_KEY=sk-xxxxxx
MODEL_NAME=gpt-4o-mini
PORT=8080
DEBUG=False

[터미널에서 실행시]
export OPENAI_API_KEY=sk-xxxxxxx
export PORT=8080

```

## 4) 서버 실행
```bash
python3 app.py
```
브라우저에서 체크:
```
http://127.0.0.1:8080/health
```

## 5) API 테스트
```bash
curl -X POST http://127.0.0.1:8080/recommend \
  -H "Content-Type: application/json" \
  -d '{
    "age": 23,
    "gender": "F",
    "height": 162,
    "weight": 55,
    "goal": "감량",
    "days": 4,
    "minutes": 40
  }'

```

## 6) 응답 예시
```bash
{
  "exercise": "전신 근력운동 3세트, 유산소 40분",
  "diet": "아침: 오트밀 / 점심: 닭가슴살 / 저녁: 샐러드 / 간식: 그릭요거트",
  "lifestyle": "수면 7시간, 스트레칭 10분",
  "trace_id": "20251105120030",
  "diet_detail": {
    "breakfast": "오트밀",
    "lunch": "닭가슴살 150g",
    "dinner": "샐러드",
    "snack": "그릭요거트",
    "total_kcal": 1800
  }
}

```
## 7)  주요 엔드포인트
```bash
Method	경로	설명
POST	/recommend	사용자 입력 받아 AI 추천 결과 반환
GET	/health	서버 상태 확인
GET	/dbcheck	DB 연결 테스트
```

## 8)  CORS / 포트 설정
```bash
서버  	포트	    설명

Flask	8080	AI 추천 서버
Spring	5000	Flask에 요청 전달
Android	앱	Spring API 호출

Flask app.py 설정 예시:
CORS(app, resources={r"/*": {"origins": "http://localhost:5000"}})
```

## 9)  테스트 시나리오
1. Flask 서버 실행
```bash
python app.py
```
2. Spring 서버 실행
```bash
mvn spring-boot:run
```
3. 통합 테스트 (Spring -> Flask)
```bash
curl -s -X POST http://localhost:5000/api/ai/recommend \
  -H "Content-Type: application/json" \
  -d '{"age":25,"gender":"M","height":175,"weight":70,"goal":"벌크업"}' | python3 -m json.tool
```
4. Android baseUrl 설정
```bash
val api = ApiClient.create("http://10.0.2.2:5000")
```

## 10) 전체 시스템 연동 구조 
```bash
Android → Spring Boot(5000) → Flask(8080) → OpenAI
```

## 11) 오류 코드
```bash
- 코드 설명
400	          필수 파라미터 누락
502 / 504	  Flask 연동 실패 (Spring 프록시 시)
500	          서버 내부 오류
```

## 12) 로그 확인
```bash
- 로그 파일: logs/
- 요청/응답 JSON 및 trace_id 저장
- 콘솔에도 요청 시 실시간 로그 표시
```

## 13) 실행 순서 요약
```bash
1. .env 파일 작성 (API 키 포함)
2. Flask(8080) 실행 → /recommend 테스트
3. Spring(5000) 실행 → Flask 연결 확인
4. Postman → /api/ai/recommend 요청
5. Android 앱 → Spring API 호출
6. 결과(JSON) 확인 ✅
```