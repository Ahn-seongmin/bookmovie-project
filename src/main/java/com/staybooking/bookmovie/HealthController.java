package com.staybooking.bookmovie;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    // 서버 실행 후 http://localhost:8080/health 로 접속해 확인
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "app", "bookmovie",
                "time", LocalDateTime.now().toString()
        );
    }
}
