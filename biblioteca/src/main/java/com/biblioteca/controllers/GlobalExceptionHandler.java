package com.biblioteca.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleValidation(IllegalArgumentException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error/400";
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleConflict(DataIntegrityViolationException ex, Model model) {
        log.warn("Conflicto de integridad de datos", ex);
        model.addAttribute("error", "No se pudo guardar: revisa que el codigo o nombre no esten duplicados y que las relaciones sean validas.");
        return "error/400";
    }

    @ExceptionHandler(Exception.class)
    public String handleUnexpected(Exception ex, Model model) {
        log.error("Error inesperado al procesar la solicitud", ex);
        model.addAttribute("error", "Ocurrio un error interno. Intenta nuevamente.");
        return "error/500";
    }
}
