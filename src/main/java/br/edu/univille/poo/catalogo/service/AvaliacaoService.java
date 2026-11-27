package br.edu.univille.poo.catalogo.service;

import br.edu.univille.poo.catalogo.model.Avaliacao;
import br.edu.univille.poo.catalogo.repository.AvaliacaoRepository;
import br.edu.univille.poo.catalogo.repository.TituloRepository;
import br.edu.univille.poo.catalogo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AvaliacaoService {

    private AvaliacaoRepository repository;
    private UsuarioRepository usuarioRepository;
    private TituloRepository tituloRepository;

    public AvaliacaoService(AvaliacaoRepository repository,
                            UsuarioRepository usuarioRepository,
                            TituloRepository tituloRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.tituloRepository = tituloRepository;
    }

    public List<Avaliacao> obterTodas() {
        return repository.findAllByOrderByDataDescIdDesc();
    }

    public List<Avaliacao> obterDoUsuario(Long usuarioId) {
        return repository.findByUsuarioIdOrderByNotaDesc(usuarioId);
    }

    public List<Avaliacao> obterDoTitulo(Long tituloId) {
        return repository.findByTituloIdOrderByDataDesc(tituloId);
    }

    public Avaliacao obterPeloId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Avaliação não encontrada."));
    }

    public long contar() {
        return repository.count();
    }

    public Avaliacao salvar(Avaliacao dados, Long usuarioId, Long tituloId) {
        if (usuarioId == null) {
            throw new IllegalArgumentException("Selecione o usuário.");
        }
        if (tituloId == null) {
            throw new IllegalArgumentException("Selecione o filme ou série.");
        }
        if (dados.getNota() == null || dados.getNota() < 1 || dados.getNota() > 5) {
            throw new IllegalArgumentException("A nota deve ser de 1 a 5.");
        }

        var existente = repository.findByUsuarioIdAndTituloId(usuarioId, tituloId);
        if (existente.isPresent() && !existente.get().getId().equals(dados.getId())) {
            throw new IllegalArgumentException("Esse usuário já avaliou esse título. Edite a avaliação existente.");
        }

        Avaliacao avaliacao = dados.getId() == null ? new Avaliacao() : obterPeloId(dados.getId());
        avaliacao.setUsuario(usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado.")));
        avaliacao.setTitulo(tituloRepository.findById(tituloId)
                .orElseThrow(() -> new IllegalArgumentException("Título não encontrado.")));
        avaliacao.setNota(dados.getNota());
        avaliacao.setComentario(dados.getComentario());
        if (avaliacao.getData() == null) {
            avaliacao.setData(LocalDate.now());
        }
        return repository.save(avaliacao);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
