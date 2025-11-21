package com.example.healthapp.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class AiRecommendService {

    private final RestTemplate restTemplate;

    // application.yml에서 읽어올 Flask 서버 주소
    @Value("${ai.server.url}")
    private String aiServerUrl;   // 예: http://localhost:8080

    public AiRecommendResponse getRecommendation(AiRecommendRequest request) {

        // 최종 요청 URL : http://localhost:8080/recommend
        String url = aiServerUrl + "/recommend";

        // 필요하면 헤더 커스터마이징 가능하지만 기본값으로도 충분
        HttpEntity<AiRecommendRequest> httpEntity = new HttpEntity<>(request);

        ResponseEntity<AiRecommendResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        httpEntity,
                        AiRecommendResponse.class
                );

        // 에러 처리 더 세게 하고 싶으면 여기서 status code 체크
        return response.getBody();
    }
}
