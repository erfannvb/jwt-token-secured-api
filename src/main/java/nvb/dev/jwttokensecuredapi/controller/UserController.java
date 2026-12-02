package nvb.dev.jwttokensecuredapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api")
public class UserController {

    @GetMapping("/user/profile")
    public ResponseEntity<String> profile(Authentication authentication) {
        return ResponseEntity.ok("Welcome " + authentication.getName());
    }

    @GetMapping("/admin/dashboard")
    public ResponseEntity<String> dashboard() {
        return ResponseEntity.ok("Welcome to the admin dashboard!");
    }

}
