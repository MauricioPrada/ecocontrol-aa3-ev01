package com.ecocontrol.controller;

import com.ecocontrol.service.MedicionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador principal del sistema EcoControl.
 * Atiende las solicitudes del usuario.
 *
 * Autor: Mauricio Prada
 */
@Controller
public class MedicionController {

    // Servicio de mediciones
    private final MedicionService medicionService;

    /**
     * Constructor del controlador.
     */
    public MedicionController(MedicionService medicionService) {

        this.medicionService = medicionService;

    }

    /**
     * Muestra la página principal del sistema.
     */
    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute(
                "mediciones",
                medicionService.listarMediciones());

        return "index";

    }

}