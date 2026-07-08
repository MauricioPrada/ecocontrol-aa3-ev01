package com.ecocontrol.repository;

import com.ecocontrol.model.Medicion;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de almacenar
 * temporalmente las mediciones.
 *
 * Autor: Mauricio Prada
 */
@Repository
public class MedicionRepository {

    // Lista que almacena las mediciones
    private final List<Medicion> mediciones = new ArrayList<>();

    /**
     * Constructor donde se cargan datos de ejemplo.
     */
    public MedicionRepository() {

        mediciones.add(new Medicion(1L,"Planta Norte","CO₂",85));

        mediciones.add(new Medicion(2L,"Planta Sur","SO₂",120));

        mediciones.add(new Medicion(3L,"Planta Central","NOx",70));

    }

    /**
     * Devuelve todas las mediciones registradas.
     */
    public List<Medicion> obtenerMediciones() {

        return mediciones;

    }

}