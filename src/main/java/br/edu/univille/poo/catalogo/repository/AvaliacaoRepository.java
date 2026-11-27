package br.edu.univille.poo.catalogo.repository;

import br.edu.univille.poo.catalogo.model.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
    List<Avaliacao> findAllByOrderByDataDescIdDesc();
    List<Avaliacao> findByUsuarioIdOrderByNotaDesc(Long usuarioId);
    List<Avaliacao> findByTituloIdOrderByDataDesc(Long tituloId);
    Optional<Avaliacao> findByUsuarioIdAndTituloId(Long usuarioId, Long tituloId);
    void deleteByTituloId(Long tituloId);
    void deleteByUsuarioId(Long usuarioId);
}
