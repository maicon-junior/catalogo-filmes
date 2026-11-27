package br.edu.univille.poo.catalogo.controller;

import br.edu.univille.poo.catalogo.model.Genero;
import br.edu.univille.poo.catalogo.model.TipoTitulo;
import br.edu.univille.poo.catalogo.model.Titulo;
import br.edu.univille.poo.catalogo.service.AvaliacaoService;
import br.edu.univille.poo.catalogo.service.GeneroService;
import br.edu.univille.poo.catalogo.service.IAService;
import br.edu.univille.poo.catalogo.service.TituloService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/titulos")
public class TituloController {

    private TituloService service;
    private GeneroService generoService;
    private AvaliacaoService avaliacaoService;
    private IAService iaService;

    public TituloController(TituloService service, GeneroService generoService,
                            AvaliacaoService avaliacaoService, IAService iaService) {
        this.service = service;
        this.generoService = generoService;
        this.avaliacaoService = avaliacaoService;
        this.iaService = iaService;
    }

    @GetMapping
    public ModelAndView index(@RequestParam(required = false) String nome,
                              @RequestParam(required = false) Long generoId,
                              @RequestParam(required = false) TipoTitulo tipo) {
        var mv = new ModelAndView("titulo/lista");
        mv.addObject("menu", "titulos");
        mv.addObject("titulos", service.pesquisar(nome, generoId, tipo));
        mv.addObject("generos", generoService.obterTodos());
        mv.addObject("tipos", TipoTitulo.values());
        mv.addObject("nome", nome);
        mv.addObject("generoId", generoId);
        mv.addObject("tipo", tipo);
        return mv;
    }

    @GetMapping("/{id}")
    public ModelAndView detalhe(@PathVariable Long id) {
        return telaDetalhe(id);
    }

    @PostMapping("/{id}/parecidos")
    public ModelAndView parecidos(@PathVariable Long id) {
        var mv = telaDetalhe(id);
        try {
            mv.addObject("parecidos", iaService.buscarParecidos(id));
        } catch (IllegalArgumentException | IllegalStateException e) {
            mv.addObject("erro", e.getMessage());
        }
        return mv;
    }

    @GetMapping("/novo")
    public ModelAndView novo() {
        return formulario(new Titulo(), List.of(), null);
    }

    @GetMapping("/{id}/editar")
    public ModelAndView editar(@PathVariable Long id) {
        Titulo titulo = service.obterPeloId(id);
        List<Long> generoIds = titulo.getGeneros().stream().map(Genero::getId).toList();
        return formulario(titulo, generoIds, null);
    }

    @PostMapping("/salvar")
    public ModelAndView salvar(@ModelAttribute Titulo titulo,
                               @RequestParam(required = false) List<Long> generoIds,
                               RedirectAttributes redirect) {
        try {
            Titulo salvo = service.salvar(titulo, generoIds);
            redirect.addFlashAttribute("mensagem", "Título salvo com sucesso.");
            return new ModelAndView("redirect:/titulos/" + salvo.getId());
        } catch (IllegalArgumentException e) {
            return formulario(titulo, generoIds == null ? List.of() : generoIds, e.getMessage());
        }
    }

    @PostMapping("/{id}/excluir")
    public ModelAndView excluir(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            service.excluir(id);
            redirect.addFlashAttribute("mensagem", "Título excluído.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return new ModelAndView("redirect:/titulos");
    }

    private ModelAndView telaDetalhe(Long id) {
        var mv = new ModelAndView("titulo/detalhe");
        mv.addObject("menu", "titulos");
        mv.addObject("titulo", service.obterPeloId(id));
        mv.addObject("avaliacoes", avaliacaoService.obterDoTitulo(id));
        return mv;
    }

    private ModelAndView formulario(Titulo titulo, List<Long> generoIds, String erro) {
        var mv = new ModelAndView("titulo/form");
        mv.addObject("menu", "titulos");
        mv.addObject("titulo", titulo);
        mv.addObject("generoIds", generoIds);
        mv.addObject("generos", generoService.obterTodos());
        mv.addObject("tipos", TipoTitulo.values());
        mv.addObject("erro", erro);
        return mv;
    }
}
