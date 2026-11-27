package br.edu.univille.poo.catalogo.controller;

import br.edu.univille.poo.catalogo.model.Usuario;
import br.edu.univille.poo.catalogo.service.AvaliacaoService;
import br.edu.univille.poo.catalogo.service.IAService;
import br.edu.univille.poo.catalogo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private UsuarioService service;
    private AvaliacaoService avaliacaoService;
    private IAService iaService;

    public UsuarioController(UsuarioService service, AvaliacaoService avaliacaoService, IAService iaService) {
        this.service = service;
        this.avaliacaoService = avaliacaoService;
        this.iaService = iaService;
    }

    @GetMapping
    public ModelAndView index() {
        var mv = new ModelAndView("usuario/lista");
        mv.addObject("menu", "usuarios");
        mv.addObject("usuarios", service.obterTodos());
        return mv;
    }

    @GetMapping("/{id}")
    public ModelAndView detalhe(@PathVariable Long id) {
        return telaDetalhe(id);
    }

    @PostMapping("/{id}/recomendar")
    public ModelAndView recomendar(@PathVariable Long id) {
        var mv = telaDetalhe(id);
        try {
            mv.addObject("recomendacoes", iaService.recomendarParaUsuario(id));
        } catch (IllegalArgumentException | IllegalStateException e) {
            mv.addObject("erro", e.getMessage());
        }
        return mv;
    }

    @GetMapping("/novo")
    public ModelAndView novo() {
        return formulario(new Usuario(), null);
    }

    @GetMapping("/{id}/editar")
    public ModelAndView editar(@PathVariable Long id) {
        return formulario(service.obterPeloId(id), null);
    }

    @PostMapping("/salvar")
    public ModelAndView salvar(@ModelAttribute Usuario usuario, RedirectAttributes redirect) {
        try {
            service.salvar(usuario);
            redirect.addFlashAttribute("mensagem", "Usuário salvo com sucesso.");
            return new ModelAndView("redirect:/usuarios");
        } catch (IllegalArgumentException e) {
            return formulario(usuario, e.getMessage());
        }
    }

    @PostMapping("/{id}/excluir")
    public ModelAndView excluir(@PathVariable Long id, RedirectAttributes redirect) {
        service.excluir(id);
        redirect.addFlashAttribute("mensagem", "Usuário excluído, junto com as avaliações dele.");
        return new ModelAndView("redirect:/usuarios");
    }

    private ModelAndView telaDetalhe(Long id) {
        var mv = new ModelAndView("usuario/detalhe");
        mv.addObject("menu", "usuarios");
        mv.addObject("usuario", service.obterPeloId(id));
        mv.addObject("avaliacoes", avaliacaoService.obterDoUsuario(id));
        return mv;
    }

    private ModelAndView formulario(Usuario usuario, String erro) {
        var mv = new ModelAndView("usuario/form");
        mv.addObject("menu", "usuarios");
        mv.addObject("usuario", usuario);
        mv.addObject("erro", erro);
        return mv;
    }
}
