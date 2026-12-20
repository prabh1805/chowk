package in.chowk.auth.service;

import in.chowk.auth.dto.RegisterRequest;
import in.chowk.auth.entity.User;
import in.chowk.auth.enums.Role;
import in.chowk.auth.exception.EmailAlreadyExistsException;
import in.chowk.auth.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UUID register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();

        if(userRepository.existsByEmail(email)){
            throw new EmailAlreadyExistsException(email);
        }

        User user = User.builder()
                .fullName(request.fullName())
                .email(email)
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(request.role().toRole())
                .build();

        try {
            return userRepository.saveAndFlush(user).getId();
        } catch (DataIntegrityViolationException ex) {
            throw new EmailAlreadyExistsException(email);
        }
    }
}
