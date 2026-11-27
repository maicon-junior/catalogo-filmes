package br.edu.univille.poo.catalogo.repository;

import br.edu.univille.poo.catalogo.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GeneroRepository extends JpaRepository<Genero, Long> {
    List<Genero> findAllByOrderByNomeAsc();
    Optional<Genero> findByNomeIgnoreCase(String nome);
}
