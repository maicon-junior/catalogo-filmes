package br.edu.univille.poo.catalogo.repository;

import br.edu.univille.poo.catalogo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findAllByOrderByNomeAsc();
    Optional<Usuario> findByEmailIgnoreCase(String email);
}
