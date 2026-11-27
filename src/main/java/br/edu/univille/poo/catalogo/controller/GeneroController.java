package br.edu.univille.poo.catalogo.controller;

import br.edu.univille.poo.catalogo.model.Genero;
import br.edu.univille.poo.catalogo.service.GeneroService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    private GeneroService service;

    public GeneroController(GeneroService service) {
        this.service = service;
    }

    @GetMapping
    public ModelAndView index() {
        var mv = new ModelAndView("genero/lista");
        mv.addObject("menu", "generos");
        mv.addObject("generos", service.obterTodos());
        return mv;
    }

    @GetMapping("/novo")
    public ModelAndView novo() {
        return formulario(new Genero(), null);
    }

    @GetMapping("/{id}/editar")
    public ModelAndView editar(@PathVariable Long id) {
        return formulario(service.obterPeloId(id), null);
    }

    @PostMapping("/salvar")
    public ModelAndView salvar(@ModelAttribute Genero genero, RedirectAttributes redirect) {
        try {
            service.salvar(genero);
            redirect.addFlashAttribute("mensagem", "Gênero salvo com sucesso.");
            return new ModelAndView("redirect:/generos");
        } catch (IllegalArgumentException e) {
            return formulario(genero, e.getMessage());
        }
    }

    @PostMapping("/{id}/excluir")
    public ModelAndView excluir(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            service.excluir(id);
            redirect.addFlashAttribute("mensagem", "Gênero excluído.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return new ModelAndView("redirect:/generos");
    }

    private ModelAndView formulario(Genero genero, String erro) {
        var mv = new ModelAndView("genero/form");
        mv.addObject("menu", "generos");
        mv.addObject("genero", genero);
        mv.addObject("erro", erro);
        return mv;
    }
}
