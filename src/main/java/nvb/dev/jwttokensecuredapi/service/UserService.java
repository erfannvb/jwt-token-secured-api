package nvb.dev.jwttokensecuredapi.service;

import lombok.RequiredArgsConstructor;
import nvb.dev.jwttokensecuredapi.dto.RegisterUserRequest;
import nvb.dev.jwttokensecuredapi.dto.RegisterUserResponse;
import nvb.dev.jwttokensecuredapi.entity.Role;
import nvb.dev.jwttokensecuredapi.entity.UserEntity;
import nvb.dev.jwttokensecuredapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest) {
        String hashedPassword = passwordEncoder.encode(registerUserRequest.password());

        UserEntity user = UserEntity.builder()
                .username(registerUserRequest.username())
                .password(hashedPassword)
                .role(Role.getByName(registerUserRequest.role()))
                .enabled(true)
                .build();

        UserEntity savedUser = userRepository.save(user);
        return new RegisterUserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole().name());
    }

}
