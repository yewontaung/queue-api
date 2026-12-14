package dev.vibe.queue.security;

import dev.vibe.queue.utils.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class LoginService {

    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    public TokenResult login(LoginForm form) {
        var authentication = authenticationManager.authenticate(form.authentication());
        var user = (CustomUserDetails) authentication.getPrincipal();
        assert user != null;
        var token = tokenService.generateToken(user);
        return new TokenResult(
                token, "Bearer", tokenService.getExpiration()
        );
    }
}
