package dev.vibe.queue.security;

import jakarta.validation.constraints.NotBlank;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

record LoginForm(
        @NotBlank(message = "Please enter email.")
        String email,
        @NotBlank(message = "Please enter password.")
        String password
) {
    public Authentication authentication() {
        return UsernamePasswordAuthenticationToken.unauthenticated(email, password);
    }
}
