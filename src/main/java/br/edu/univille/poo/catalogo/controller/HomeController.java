package br.edu.univille.poo.catalogo.controller;

import br.edu.univille.poo.catalogo.service.AvaliacaoService;
import br.edu.univille.poo.catalogo.service.TituloService;
import br.edu.univille.poo.catalogo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/")
public class HomeController {

    private TituloService tituloService;
    private UsuarioService usuarioService;
    private AvaliacaoService avaliacaoService;

    public HomeController(TituloService tituloService, UsuarioService usuarioService, AvaliacaoService avaliacaoService) {
        this.tituloService = tituloService;
        this.usuarioService = usuarioService;
        this.avaliacaoService = avaliacaoService;
    }

    @GetMapping
    public ModelAndView index() {
        var mv = new ModelAndView("home");
        mv.addObject("menu", "inicio");
        mv.addObject("totalTitulos", tituloService.contar());
        mv.addObject("totalUsuarios", usuarioService.contar());
        mv.addObject("totalAvaliacoes", avaliacaoService.contar());
        var melhores = tituloService.obterMelhorAvaliados(12);
        mv.addObject("melhores", melhores);
        mv.addObject("recentes", tituloService.obterRecentes());
        mv.addObject("destaque", melhores.stream()
                .filter(t -> t.getFundoUrl() != null || t.getPosterUrl() != null)
                .findFirst()
                .orElse(melhores.isEmpty() ? null : melhores.get(0)));
        return mv;
    }
}
