package br.edu.univille.poo.catalogo.service;

import br.edu.univille.poo.catalogo.model.Usuario;
import br.edu.univille.poo.catalogo.repository.AvaliacaoRepository;
import br.edu.univille.poo.catalogo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private UsuarioRepository repository;
    private AvaliacaoRepository avaliacaoRepository;

    public UsuarioService(UsuarioRepository repository, AvaliacaoRepository avaliacaoRepository) {
        this.repository = repository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    public List<Usuario> obterTodos() {
        return repository.findAllByOrderByNomeAsc();
    }

    public Usuario obterPeloId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));
    }

    public long contar() {
        return repository.count();
    }

    public Usuario salvar(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome do usuário.");
        }
        if (usuario.getEmail() == null || !usuario.getEmail().contains("@")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        usuario.setNome(usuario.getNome().trim());
        usuario.setEmail(usuario.getEmail().trim().toLowerCase());

        var existente = repository.findByEmailIgnoreCase(usuario.getEmail());
        if (existente.isPresent() && !existente.get().getId().equals(usuario.getId())) {
            throw new IllegalArgumentException("Já existe um usuário com esse e-mail.");
        }
        return repository.save(usuario);
    }

    @Transactional
    public void excluir(Long id) {
        Usuario usuario = obterPeloId(id);
        avaliacaoRepository.deleteByUsuarioId(id);
        repository.delete(usuario);
    }
}
