package br.edu.ifsp.pw3.prw3_avaliacao3.repository;

import br.edu.ifsp.pw3.prw3_avaliacao3.domain.Conserto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConsertoRepository extends JpaRepository<Conserto, Long> {
    List<Conserto> findAllByAtivoTrue();

    Page<Conserto> findAllByAtivoTrue(Pageable paginacao);
}