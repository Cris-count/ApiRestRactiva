package com.example.auth.adapters.outbound.repository;

import com.example.auth.domain.model.Role;
import com.example.auth.domain.model.User;
import com.example.auth.domain.port.UserPort;
import com.example.auth.infrastructure.entity.UserEntity;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserRepositoryAdapter implements UserPort {

    private final UserR2dbcRepository repository;

    public UserRepositoryAdapter(UserR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<User> findByUsername(String username) {
        return repository.findByUsername(username)
                .map(this::toDomain);
    }

    @Override
    public Mono<User> save(User user) {
        UserEntity entity = toEntity(user);
        return repository.save(entity)
                .map(this::toDomain);
    }

    private UserEntity toEntity(User user) {
        UserEntity e = new UserEntity();
        e.setId(user.getId());
        e.setUsername(user.getUsername());
        e.setPassword(user.getPassword());
        e.setRoles(user.getRoles().stream().map(Enum::name).collect(Collectors.joining(",")));
        return e;
    }

    private User toDomain(UserEntity entity) {
        Set<Role> roles = Arrays.stream(entity.getRoles().split(","))
                .map(String::trim)
                .map(Role::valueOf)
                .collect(Collectors.toSet());
        return new User(entity.getId(), entity.getUsername(), entity.getPassword(), roles);
    }
}
