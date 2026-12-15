package com.repaso.controlleradvice;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record User(Long id, @NotBlank(message = "El nombre es obligatorio") String name,
                   @Email(message = "Email no válido") String email) {}
