package br.edu.univille.poo.catalogo.controller;

import br.edu.univille.poo.catalogo.model.Avaliacao;
import br.edu.univille.poo.catalogo.service.AvaliacaoService;
import br.edu.univille.poo.catalogo.service.TituloService;
import br.edu.univille.poo.catalogo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    private AvaliacaoService service;
    private UsuarioService usuarioService;
    private TituloService tituloService;

    public AvaliacaoController(AvaliacaoService service, UsuarioService usuarioService, TituloService tituloService) {
        this.service = service;
        this.usuarioService = usuarioService;
        this.tituloService = tituloService;
    }

    @GetMapping
    public ModelAndView index() {
        var mv = new ModelAndView("avaliacao/lista");
        mv.addObject("menu", "avaliacoes");
        mv.addObject("avaliacoes", service.obterTodas());
        return mv;
    }

    @GetMapping("/novo")
    public ModelAndView novo(@RequestParam(required = false) Long tituloId,
                             @RequestParam(required = false) Long usuarioId) {
        return formulario(new Avaliacao(), usuarioId, tituloId, null);
    }

    @GetMapping("/{id}/editar")
    public ModelAndView editar(@PathVariable Long id) {
        Avaliacao avaliacao = service.obterPeloId(id);
        return formulario(avaliacao, avaliacao.getUsuario().getId(), avaliacao.getTitulo().getId(), null);
    }

    @PostMapping("/salvar")
    public ModelAndView salvar(@ModelAttribute Avaliacao avaliacao,
                               @RequestParam(required = false) Long usuarioId,
                               @RequestParam(required = false) Long tituloId,
                               RedirectAttributes redirect) {
        try {
            service.salvar(avaliacao, usuarioId, tituloId);
            redirect.addFlashAttribute("mensagem", "Avaliação salva com sucesso.");
            return new ModelAndView("redirect:/avaliacoes");
        } catch (IllegalArgumentException e) {
            return formulario(avaliacao, usuarioId, tituloId, e.getMessage());
        }
    }

    @PostMapping("/{id}/excluir")
    public ModelAndView excluir(@PathVariable Long id, RedirectAttributes redirect) {
        service.excluir(id);
        redirect.addFlashAttribute("mensagem", "Avaliação excluída.");
        return new ModelAndView("redirect:/avaliacoes");
    }

    private ModelAndView formulario(Avaliacao avaliacao, Long usuarioId, Long tituloId, String erro) {
        var mv = new ModelAndView("avaliacao/form");
        mv.addObject("menu", "avaliacoes");
        mv.addObject("avaliacao", avaliacao);
        mv.addObject("usuarioId", usuarioId);
        mv.addObject("tituloId", tituloId);
        mv.addObject("usuarios", usuarioService.obterTodos());
        mv.addObject("titulos", tituloService.obterTodos());
        mv.addObject("erro", erro);
        return mv;
    }
}
