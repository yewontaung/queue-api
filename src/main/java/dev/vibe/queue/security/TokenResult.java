package dev.vibe.queue.security;

public record TokenResult(
        String accessToken,
        String accessType,
        long expiresIn
) {
}
