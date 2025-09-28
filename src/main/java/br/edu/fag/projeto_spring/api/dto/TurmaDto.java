package br.edu.fag.projeto_spring.api.dto;

import jakarta.validation.constraints.NotBlank;

public record TurmaDto(
        Long id,
        @NotBlank String nome,
        @NotBlank String periodo,
        @NotBlank String curso
) {}
