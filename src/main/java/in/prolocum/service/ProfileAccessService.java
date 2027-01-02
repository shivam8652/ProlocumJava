package in.prolocum.service;

import java.time.Duration;
import java.util.UUID;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProfileAccessService {

    private final StringRedisTemplate redis;

    public ProfileAccessService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    // Generate access token
    public String generateAccessToken(Long userId) {

        String token = UUID.randomUUID().toString();

        redis.opsForValue().set(
                "session:" + token,
                userId.toString(),
                Duration.ofMinutes(30)
        );

        return token;
    }

    // Get authenticated user ID
    public Long getUserId(String token) {

        if (token == null || token.isBlank()) {
            return null;
        }

        String userId = redis.opsForValue()
                .get("session:" + token);

        if (userId == null) {
            return null;
        }

        return Long.valueOf(userId);
    }
}