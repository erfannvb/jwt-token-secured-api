package nvb.dev.jwttokensecuredapi.controller;

import lombok.RequiredArgsConstructor;
import nvb.dev.jwttokensecuredapi.dto.LoginRequest;
import nvb.dev.jwttokensecuredapi.dto.TokenResponse;
import nvb.dev.jwttokensecuredapi.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping(path = "/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.username(),
                        loginRequest.password()
                )
        );

        String accessToken = jwtService.generateToken(authentication);

        return ResponseEntity
                .ok(new TokenResponse(accessToken, "Bearer", 900));
    }

}
