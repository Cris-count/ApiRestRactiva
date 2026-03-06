package com.example.auth.infrastructure.config;

import com.example.auth.application.usecase.LoginUseCase;
import com.example.auth.application.usecase.RegisterUseCase;
import com.example.auth.application.usecase.ValidateTokenUseCase;
import com.example.auth.domain.port.TokenPort;
import com.example.auth.domain.port.UserPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BeanConfig {

    @Bean
    public LoginUseCase loginUseCase(UserPort userPort, TokenPort tokenPort, PasswordEncoder passwordEncoder) {
        return new LoginUseCase(userPort, tokenPort, passwordEncoder);
    }

    @Bean
    public RegisterUseCase registerUseCase(UserPort userPort, PasswordEncoder passwordEncoder) {
        return new RegisterUseCase(userPort, passwordEncoder);
    }

    @Bean
    public ValidateTokenUseCase validateTokenUseCase(TokenPort tokenPort) {
        return new ValidateTokenUseCase(tokenPort);
    }
}
