package com.gateway.api_gateway;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterService {
    private final StringRedisTemplate redisTemplate;

    private static final int LIMIT = 5;
    private static final int WINDOW = 60; // in seconds

    public RateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String apiKey) {
        String key = "rate: " + apiKey;
        String value = redisTemplate.opsForValue().get(key);

        if (value == null) {
            redisTemplate.opsForValue().set(key, "1", Duration.ofSeconds(WINDOW));
            return true;
        }
        int count = Integer.parseInt(value);

        if(count >= LIMIT) {
            return false;
        }

        redisTemplate.opsForValue().increment(key);

        return true;
    }
}
