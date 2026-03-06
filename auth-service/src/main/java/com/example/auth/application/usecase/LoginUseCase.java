package com.example.auth.application.usecase;

import com.example.auth.domain.model.User;
import com.example.auth.domain.port.TokenPort;
import com.example.auth.domain.port.UserPort;
import reactor.core.publisher.Mono;
import org.springframework.security.crypto.password.PasswordEncoder;

public class LoginUseCase {

    private final UserPort userPort;
    private final TokenPort tokenPort;
    private final PasswordEncoder passwordEncoder;

    public LoginUseCase(UserPort userPort, TokenPort tokenPort, PasswordEncoder passwordEncoder) {
        this.userPort = userPort;
        this.tokenPort = tokenPort;
        this.passwordEncoder = passwordEncoder;
    }

    public Mono<String> execute(String username, String password) {
        return userPort.findByUsername(username)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .flatMap(tokenPort::generateToken)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Credenciales inválidas")));
    }
}
