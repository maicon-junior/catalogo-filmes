package br.edu.univille.poo.catalogo.controller;

import br.edu.univille.poo.catalogo.service.IAService;
import br.edu.univille.poo.catalogo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/ia")
public class IAController {

    private IAService iaService;
    private UsuarioService usuarioService;

    public IAController(IAService iaService, UsuarioService usuarioService) {
        this.iaService = iaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ModelAndView index() {
        return tela();
    }

    @PostMapping("/perguntar")
    public ModelAndView perguntar(@RequestParam String pergunta,
                                  @RequestParam(required = false) Long usuarioId) {
        var mv = tela();
        mv.addObject("pergunta", pergunta);
        mv.addObject("usuarioPergunta", usuarioId);
        try {
            mv.addObject("resposta", iaService.perguntar(pergunta, usuarioId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            mv.addObject("erro", e.getMessage());
        }
        return mv;
    }

    @PostMapping("/recomendar")
    public ModelAndView recomendar(@RequestParam(required = false) Long usuarioId) {
        var mv = tela();
        mv.addObject("usuarioRecomendacao", usuarioId);
        try {
            if (usuarioId == null) {
                throw new IllegalArgumentException("Selecione um usuário.");
            }
            mv.addObject("usuarioSelecionado", usuarioService.obterPeloId(usuarioId));
            mv.addObject("recomendacoes", iaService.recomendarParaUsuario(usuarioId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            mv.addObject("erro", e.getMessage());
        }
        return mv;
    }

    private ModelAndView tela() {
        var mv = new ModelAndView("ia/index");
        mv.addObject("menu", "ia");
        mv.addObject("usuarios", usuarioService.obterTodos());
        return mv;
    }
}
