package br.edu.ifsp.pw3.prw3_avaliacao3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DadosVeiculo(
        @NotBlank
        String marca,

        @NotBlank
        String modelo,

        @NotBlank
        @Pattern(regexp = "\\d{4}") // exatament 4 números
        String ano,

        String cor // sem anotação pq n é obrigatorio
) {}