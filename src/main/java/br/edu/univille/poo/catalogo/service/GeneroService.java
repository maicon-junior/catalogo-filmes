package br.edu.univille.poo.catalogo.service;

import br.edu.univille.poo.catalogo.model.Genero;
import br.edu.univille.poo.catalogo.repository.GeneroRepository;
import br.edu.univille.poo.catalogo.repository.TituloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeneroService {

    private GeneroRepository repository;
    private TituloRepository tituloRepository;

    public GeneroService(GeneroRepository repository, TituloRepository tituloRepository) {
        this.repository = repository;
        this.tituloRepository = tituloRepository;
    }

    public List<Genero> obterTodos() {
        return repository.findAllByOrderByNomeAsc();
    }

    public Genero obterPeloId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Gênero não encontrado."));
    }

    public Genero salvar(Genero genero) {
        if (genero.getNome() == null || genero.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome do gênero.");
        }
        genero.setNome(genero.getNome().trim());

        var existente = repository.findByNomeIgnoreCase(genero.getNome());
        if (existente.isPresent() && !existente.get().getId().equals(genero.getId())) {
            throw new IllegalArgumentException("Já existe um gênero com esse nome.");
        }
        return repository.save(genero);
    }

    public void excluir(Long id) {
        if (tituloRepository.existsByGenerosId(id)) {
            throw new IllegalArgumentException("Esse gênero está em uso por algum título e não pode ser excluído.");
        }
        repository.deleteById(id);
    }
}
