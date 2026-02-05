package com.DAMAccesoADatos.Practica_Spring.Repository;


import com.DAMAccesoADatos.Practica_Spring.Entity.Sublimacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Locale;

public interface SublimacionRepository extends JpaRepository<Sublimacion, Long> {

    // ya incluido List<Sublimacion> findAll();

    // ya incluido List<Sublimacion> findById(int id);

    List<Sublimacion> findByCombinacion(String combinacion);

    List<Sublimacion> findByCategoria(String categoria);

    // ya incluido void deleteSublimacion(int id);

    void deleteAllSublimaciones();

}
