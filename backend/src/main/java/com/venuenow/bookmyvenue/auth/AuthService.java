
package com.venuenow.bookmyvenue.auth;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.venuenow.bookmyvenue.auth.dto.RegisterRequest;
import com.venuenow.bookmyvenue.auth.dto.RegisterResponse;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AuthService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public RegisterResponse register(RegisterRequest request) {

        // 1. Check whether email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyRegisteredException("Email already registered");
        }

        // 2. Create a new User
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // 3. Hash the password
        String hashedPassword =
                passwordEncoder.encode(request.getPassword());

        user.setPasswordHash(hashedPassword);

        // 4. Set default role and creation time
        user.setRole(Role.CUSTOMER);
        user.setCreatedAt(Instant.now());

        // 5. Save user in database
        User savedUser = userRepository.save(user);

        // 6. Return response without password/hash
        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getCreatedAt()
        );
    }
}
