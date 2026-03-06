package com.example.auth.adapters.inbound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "Usuario es requerido")
    @Size(min = 3, max = 100)
    private String username;

    @NotBlank(message = "Contraseña es requerida")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;

    @Pattern(regexp = "^(ADMIN|USER)?$", message = "Rol debe ser ADMIN o USER")
    private String role;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return (role != null && !role.isBlank()) ? role : "USER";
    }

    public void setRole(String role) {
        this.role = role;
    }
}
