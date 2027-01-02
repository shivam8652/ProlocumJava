package in.prolocum.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

@Service
public class SignupVerificationService {

    private final StringRedisTemplate redis;

    public SignupVerificationService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    private static final long TTL = 600;

    public void saveOtp(String mobileNumber, String otp) {

        String script = """
            redis.call('SET', KEYS[1], ARGV[1], 'EX', ARGV[2])
            redis.call('DEL', KEYS[2])
            return 1
            """;

        redis.execute(
                new DefaultRedisScript<>(script, Long.class),
                List.of(
                    "signup:otp:" + mobileNumber,
                    "signup:attempts:" + mobileNumber
                ),
                otp,
                String.valueOf(TTL)
        );
    }

    public VerificationResult verifyOtp(
            String mobileNumber, String otp) {

        String token = UUID.randomUUID().toString();

        String script = """
            local saved = redis.call('GET', KEYS[1])

            if not saved then
                return 0
            end

            if saved ~= ARGV[1] then
                local attempts = redis.call('INCR', KEYS[2])
                local ttl = redis.call('TTL', KEYS[1])
                redis.call('EXPIRE', KEYS[2], math.max(ttl, 1))

                if attempts >= 5 then
                    redis.call('DEL', KEYS[1], KEYS[2])
                end

                return -1
            end

            redis.call('SET', KEYS[3], ARGV[2], 'EX', ARGV[3])
            redis.call('DEL', KEYS[1], KEYS[2])

            return 1
            """;

        Long result = redis.execute(
                new DefaultRedisScript<>(script, Long.class),
                List.of(
                    "signup:otp:" + mobileNumber,
                    "signup:attempts:" + mobileNumber,
                    "signup:registration:" + token
                ),
                otp,
                mobileNumber,
                String.valueOf(TTL)
        );

        if (Long.valueOf(1).equals(result)) {
            return new VerificationResult("VERIFIED", token);
        }

        if (Long.valueOf(-1).equals(result)) {
            return new VerificationResult("WRONG", null);
        }

        if (Long.valueOf(0).equals(result)) {
            return new VerificationResult("EXPIRED", null);
        }

        throw new IllegalStateException("OTP verification failed");
    }

   public boolean consumeRegistrationToken(
        String mobileNumber, String token) {

    String key = "signup:registration:" + token;

    String script = """
        if redis.call('GET', KEYS[1]) == ARGV[1] then
            return redis.call('DEL', KEYS[1])
        end

        return 0
        """;

    Long result = redis.execute(
            new DefaultRedisScript<>(script, Long.class),
            List.of(key),
            mobileNumber
    );

    return Long.valueOf(1).equals(result);
}
    public record VerificationResult(
            String status,
            String registrationToken
    ) {}
}