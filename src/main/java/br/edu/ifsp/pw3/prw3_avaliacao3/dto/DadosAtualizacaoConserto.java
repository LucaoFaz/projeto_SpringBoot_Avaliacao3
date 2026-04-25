package br.edu.ifsp.pw3.prw3_avaliacao3.dto;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoConserto(
        @NotNull Long id,
        String dataSaida,
        String nomeMecanico,
        Integer anosExperiencia
) {}
