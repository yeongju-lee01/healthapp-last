package com.example.healthapp.ai;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiRecommendController {

    private final AiRecommendService aiRecommendService;

    @PostMapping("/recommend")
    public ResponseEntity<AiRecommendResponse> recommend(@RequestBody AiRecommendRequest request) {

        log.info(">>> /api/ai/recommend 요청 수신: {}", request);

        if (request.getDays() == 0) {
            request.setDays(3);
        }
        if (request.getMinutes() == 0) {
            request.setMinutes(45);
        }

        try {
            AiRecommendResponse response = aiRecommendService.getRecommendation(request);

            log.info(">>> AI 추천 응답 수신 성공: {}", response);
            return ResponseEntity.ok(response);

        } catch (Exception e) {

            log.error(">>> AI 추천 처리 도중 예외 발생!", e);
            throw e;  // 여기서 다시 던져야 콘솔에 빨간색 스택트레이스가 찍힘
        }
    }
}
