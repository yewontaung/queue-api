package dev.vibe.queue.security;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
class LoginController {

    private final LoginService loginService;

    @PostMapping("token")
    TokenResult login(@Validated @RequestBody LoginForm form) {
        return loginService.login(form);
    }

}
