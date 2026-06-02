package dev.danvega.jwt.service;

import dev.danvega.jwt.model.MyFakeUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
public class TokenService {

    private final JwtEncoder encoder;

    public TokenService(JwtEncoder encoder) {
        this.encoder = encoder;
    }

//    public String generateToken(Authentication authentication) {
//        Instant now = Instant.now();
//        String scope = authentication.getAuthorities().stream()
//                .map(GrantedAuthority::getAuthority)
//                .collect(Collectors.joining(" "));
//        JwtClaimsSet claims = JwtClaimsSet.builder()
//                .issuer("self")
//                .issuedAt(now)
//                .expiresAt(now.plus(1, ChronoUnit.HOURS))
//                .subject(authentication.getName())
//                .claim("scope", scope)
//                .build();
//        return this.encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
//    }

    private CustomUserDetailsService customUserDetailsService;

    public String generateToken(Authentication authentication) {
        Instant now = Instant.now();
        String username = authentication.getName();


        String scope = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(" "));


        JwtClaimsSet.Builder claimsBuilder = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plus(1, ChronoUnit.HOURS))
                .subject(username)
                .claim("scope", scope);

        try {
            MyFakeUser fakeUser = customUserDetailsService.getFakeUserByUsername(username);
            if (fakeUser != null) {
                claimsBuilder.claim("userId", fakeUser.getId());
                claimsBuilder.claim("email", fakeUser.getEmail());
            }
        } catch (Exception e) {

        }

        JwtClaimsSet claims = claimsBuilder.build();
        return this.encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}
