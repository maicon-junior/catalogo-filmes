package br.edu.univille.poo.catalogo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.support.RequestContextUtils;

@ControllerAdvice
public class ErroController {

    @ExceptionHandler(IllegalArgumentException.class)
    public ModelAndView naoEncontrado(IllegalArgumentException e, HttpServletRequest request) {
        RequestContextUtils.getOutputFlashMap(request).put("erro", e.getMessage());
        return new ModelAndView("redirect:/");
    }
}
