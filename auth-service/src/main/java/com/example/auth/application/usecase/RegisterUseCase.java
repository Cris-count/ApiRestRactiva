package com.example.auth.application.usecase;

import com.example.auth.domain.model.Role;
import com.example.auth.domain.model.User;
import com.example.auth.domain.port.UserPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import reactor.core.publisher.Mono;

import java.util.Set;

public class RegisterUseCase {

    private final UserPort userPort;
    private final PasswordEncoder passwordEncoder;

    public RegisterUseCase(UserPort userPort, PasswordEncoder passwordEncoder) {
        this.userPort = userPort;
        this.passwordEncoder = passwordEncoder;
    }

    public Mono<User> execute(String username, String password, String roleStr) {
        Role role = (roleStr != null && roleStr.equalsIgnoreCase("ADMIN")) ? Role.ADMIN : Role.USER;
        return userPort.findByUsername(username)
                .flatMap(existing -> Mono.<User>error(new IllegalArgumentException("El usuario ya existe: " + username)))
                .switchIfEmpty(Mono.defer(() -> {
                    User user = new User();
                    user.setUsername(username);
                    user.setPassword(passwordEncoder.encode(password));
                    user.setRoles(Set.of(role));
                    return userPort.save(user);
                }));
    }
}
