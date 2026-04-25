package br.edu.ifsp.pw3.prw3_avaliacao3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosMecanico(
        @NotBlank
        String nome,

        @NotNull
        Integer anosExperiencia
) {}