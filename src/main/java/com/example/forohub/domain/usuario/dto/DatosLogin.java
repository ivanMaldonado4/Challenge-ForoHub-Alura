package com.example.forohub.domain.usuario.dto;

import jakarta.validation.constraints.NotBlank;

public record DatosLogin(
        @NotBlank String email,
        @NotBlank String password
) {
}