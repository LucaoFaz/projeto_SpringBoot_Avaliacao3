package br.edu.ifsp.pw3.prw3_avaliacao3.controller;

import br.edu.ifsp.pw3.prw3_avaliacao3.domain.Conserto;
import br.edu.ifsp.pw3.prw3_avaliacao3.dto.DadosAtualizacaoConserto;
import br.edu.ifsp.pw3.prw3_avaliacao3.dto.DadosCadastroConserto;
import br.edu.ifsp.pw3.prw3_avaliacao3.dto.DadosDetalhamentoConserto;
import br.edu.ifsp.pw3.prw3_avaliacao3.dto.DadosListagemConserto;
import br.edu.ifsp.pw3.prw3_avaliacao3.repository.ConsertoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/consertos")
public class ConsertoController {

    @Autowired
    private ConsertoRepository repository;


    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroConserto dados, UriComponentsBuilder uriBuilder) {
        var conserto = new Conserto(dados);
        repository.save(conserto);


        var uri = uriBuilder.path("/consertos/{id}").buildAndExpand(conserto.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoConserto(conserto));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemConserto>> listar(Pageable paginacao) {
        var page = repository.findAllByAtivoTrue(paginacao).map(DadosListagemConserto::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/resumo")
    public ResponseEntity<List<DadosListagemConserto>> listarResumo() {
        var lista = repository.findAllByAtivoTrue().stream()
                .map(DadosListagemConserto::new)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id) {
        var conserto = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosDetalhamentoConserto(conserto));
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizar(@RequestBody @Valid DadosAtualizacaoConserto dados) {
        var conserto = repository.getReferenceById(dados.id());
        conserto.atualizarInformacoes(dados);
        return ResponseEntity.ok(new DadosDetalhamentoConserto(conserto));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id) {
        var conserto = repository.getReferenceById(id);
        conserto.excluir();
        return ResponseEntity.noContent().build();
    }
}