package br.edu.univille.poo.catalogo.repository;

import br.edu.univille.poo.catalogo.model.Titulo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TituloRepository extends JpaRepository<Titulo, Long> {
    List<Titulo> findAllByOrderByNomeAsc();
    List<Titulo> findTop12ByOrderByIdDesc();
    boolean existsByGenerosId(Long generoId);
}
