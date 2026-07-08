package com.ecocontrol.service;

import com.ecocontrol.model.Medicion;
import com.ecocontrol.repository.MedicionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que contiene la lógica
 * del sistema EcoControl.
 *
 * Autor: Mauricio Prada
 */
@Service
public class MedicionService {

    // Repositorio de mediciones
    private final MedicionRepository medicionRepository;

    /**
     * Constructor del servicio.
     */
    public MedicionService(MedicionRepository medicionRepository) {
        this.medicionRepository = medicionRepository;
    }

    /**
     * Obtiene todas las mediciones.
     */
    public List<Medicion> listarMediciones() {

        return medicionRepository.obtenerMediciones();

    }

}