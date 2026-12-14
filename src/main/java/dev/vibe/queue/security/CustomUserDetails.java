package dev.vibe.queue.security;

import lombok.Getter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.UUID;

@Getter
public class CustomUserDetails extends User {

    private final UUID userId;

    public CustomUserDetails(UUID userId, UserDetails user) {
        super(user.getUsername(), user.getPassword(), user.isEnabled(), user.isAccountNonExpired(), user.isCredentialsNonExpired(), user.isAccountNonLocked(), user.getAuthorities());
        this.userId = userId;
    }

}
