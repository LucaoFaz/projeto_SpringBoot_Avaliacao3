package br.edu.ifsp.pw3.prw3_avaliacao3.dto;

import br.edu.ifsp.pw3.prw3_avaliacao3.domain.Conserto;
import br.edu.ifsp.pw3.prw3_avaliacao3.domain.Mecanico;
import br.edu.ifsp.pw3.prw3_avaliacao3.domain.Veiculo;

public record DadosDetalhamentoConserto(
        Long id,
        String dataEntrada,
        String dataSaida,
        Mecanico mecanico,
        Veiculo veiculo,
        Boolean ativo) {

    public DadosDetalhamentoConserto(Conserto conserto) {
        this(conserto.getId(), conserto.getDataEntrada(), conserto.getDataSaida(),
                conserto.getMecanico(), conserto.getVeiculo(), conserto.getAtivo());
    }
}
