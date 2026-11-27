package br.edu.univille.poo.catalogo.service;

import br.edu.univille.poo.catalogo.model.TipoTitulo;
import br.edu.univille.poo.catalogo.model.Titulo;
import br.edu.univille.poo.catalogo.repository.AvaliacaoRepository;
import br.edu.univille.poo.catalogo.repository.GeneroRepository;
import br.edu.univille.poo.catalogo.repository.TituloRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

@Service
public class TituloService {

    private TituloRepository repository;
    private GeneroRepository generoRepository;
    private AvaliacaoRepository avaliacaoRepository;

    public TituloService(TituloRepository repository,
                         GeneroRepository generoRepository,
                         AvaliacaoRepository avaliacaoRepository) {
        this.repository = repository;
        this.generoRepository = generoRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    public List<Titulo> obterTodos() {
        return repository.findAllByOrderByNomeAsc();
    }

    public List<Titulo> pesquisar(String nome, Long generoId, TipoTitulo tipo) {
        return repository.findAllByOrderByNomeAsc().stream()
                .filter(t -> nome == null || nome.isBlank()
                        || t.getNome().toLowerCase().contains(nome.trim().toLowerCase()))
                .filter(t -> generoId == null
                        || t.getGeneros().stream().anyMatch(g -> g.getId().equals(generoId)))
                .filter(t -> tipo == null || t.getTipo() == tipo)
                .toList();
    }

    public List<Titulo> obterMelhorAvaliados(int quantidade) {
        return repository.findAll().stream()
                .filter(t -> t.getMediaNotas() != null)
                .sorted(Comparator.comparing(Titulo::getMediaNotas).reversed())
                .limit(quantidade)
                .toList();
    }

    public List<Titulo> obterRecentes() {
        return repository.findTop12ByOrderByIdDesc();
    }

    public Titulo obterPeloId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Título não encontrado."));
    }

    public long contar() {
        return repository.count();
    }

    public Titulo salvar(Titulo titulo, List<Long> generoIds) {
        if (titulo.getNome() == null || titulo.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome do título.");
        }
        if (titulo.getTipo() == null) {
            throw new IllegalArgumentException("Informe se é filme ou série.");
        }
        int anoMaximo = LocalDate.now().getYear() + 2;
        if (titulo.getAnoLancamento() != null
                && (titulo.getAnoLancamento() < 1888 || titulo.getAnoLancamento() > anoMaximo)) {
            throw new IllegalArgumentException("Informe um ano de lançamento entre 1888 e " + anoMaximo + ".");
        }
        if (generoIds == null || generoIds.isEmpty()) {
            throw new IllegalArgumentException("Selecione pelo menos um gênero.");
        }
        titulo.setNome(titulo.getNome().trim());
        titulo.setPosterUrl(vazioParaNulo(titulo.getPosterUrl()));
        titulo.setFundoUrl(vazioParaNulo(titulo.getFundoUrl()));
        titulo.setGeneros(new LinkedHashSet<>(generoRepository.findAllById(generoIds)));
        return repository.save(titulo);
    }

    @Transactional
    public void excluir(Long id) {
        Titulo titulo = obterPeloId(id);
        avaliacaoRepository.deleteByTituloId(id);
        repository.delete(titulo);
    }

    private String vazioParaNulo(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }
}
