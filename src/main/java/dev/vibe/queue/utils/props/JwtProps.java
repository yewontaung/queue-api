package dev.vibe.queue.utils.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jwt")
public record JwtProps(
        String secret,
        long expiration
) {
}
