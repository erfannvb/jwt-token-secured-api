package nvb.dev.jwttokensecuredapi.controller;

import lombok.RequiredArgsConstructor;
import nvb.dev.jwttokensecuredapi.dto.RegisterUserRequest;
import nvb.dev.jwttokensecuredapi.dto.RegisterUserResponse;
import nvb.dev.jwttokensecuredapi.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(path = "/register")
    public ResponseEntity<RegisterUserResponse> register(@RequestBody RegisterUserRequest registerUserRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.registerUser(registerUserRequest));
    }

    @GetMapping("/user/profile")
    public ResponseEntity<String> profile(Authentication authentication) {
        return ResponseEntity.ok("Welcome " + authentication.getName());
    }

    @GetMapping("/admin/dashboard")
    public ResponseEntity<String> dashboard() {
        return ResponseEntity.ok("Welcome to the admin dashboard!");
    }

}
