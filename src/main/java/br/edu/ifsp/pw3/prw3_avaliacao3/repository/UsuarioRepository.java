package br.edu.ifsp.pw3.prw3_avaliacao3.repository;

import br.edu.ifsp.pw3.prw3_avaliacao3.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    UserDetails findByLogin(String login);
}
