package dev.vibe.queue.utils.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "admin")
public record AdminUserProps (
        String email,
        String name,
        String phone,
        String password
) {
}
