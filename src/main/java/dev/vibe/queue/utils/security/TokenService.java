package dev.vibe.queue.utils.security;

import dev.vibe.queue.security.CustomUserDetails;
import dev.vibe.queue.utils.props.JwtProps;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtEncoder jwtEncoder;
    private final JwtProps properties;

    public String generateToken(CustomUserDetails user) {
        var now = Instant.now();

        var claims = JwtClaimsSet.builder()
                .issuer("vibe-queue")
                .issuedAt(now)
                .expiresAt(now.plusMillis(properties.expiration()))
                .subject(user.getUsername())
                .claim("userId", user.getUserId())
                .claim(
                        "authorities",
                        user.getAuthorities().stream()
                                .map(GrantedAuthority::getAuthority)
                                .toList()
                )
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256)
                .type("JWT")
                .build();

        return jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
    }

    public long getExpiration() {
        return properties.expiration() / 1000;
    }
}
