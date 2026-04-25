package br.edu.ifsp.pw3.prw3_avaliacao3.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DadosCadastroConserto(
        @NotBlank
        @Pattern(regexp = "\\d{2}/\\d{2}/\\d{4}") // formato xx/xx/xxxx
        String dataEntrada,

        @Pattern(regexp = "\\d{2}/\\d{2}/\\d{4}")
        String dataSaida,

        @NotNull
        @Valid // validar os campos dentro de DadosMecanico
        DadosMecanico mecanico,

        @NotNull
        @Valid // validar os campos dentro de DadosVeiculo
        DadosVeiculo veiculo
) {}
