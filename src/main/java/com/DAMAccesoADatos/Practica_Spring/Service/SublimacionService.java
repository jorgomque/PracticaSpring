package com.DAMAccesoADatos.Practica_Spring.Service;

import com.DAMAccesoADatos.Practica_Spring.Entity.Categoria;
import com.DAMAccesoADatos.Practica_Spring.Entity.Sublimacion;
import com.DAMAccesoADatos.Practica_Spring.Repository.SublimacionRepository;
import com.DAMAccesoADatos.Practica_Spring.dto.SublimacionCreateRequest;
import com.DAMAccesoADatos.Practica_Spring.dto.SublimacionResponse;
import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class SublimacionService {

    private final SublimacionRepository repository;

    public SublimacionService(SublimacionRepository repository) {
        this.repository = repository;
    }

    public SublimacionResponse create(SublimacionCreateRequest request){
        Sublimacion sublimacion = new Sublimacion();

        sublimacion.setNombre(request.getNombre());
        sublimacion.setCombinacion(request.getCombinacion().toLowerCase());
        sublimacion.setNivelMaximo(request.getNivelMaximo());
        sublimacion.setEfecto(request.getEfecto());
        sublimacion.setCategoria(request.getCategoria());

        Sublimacion saved = repository.save(sublimacion);

        return mapToResponse(saved);
    }

    private SublimacionResponse mapToResponse(Sublimacion sublimacion){
        SublimacionResponse response = new SublimacionResponse();
        response.setId(sublimacion.getId());
        response.setNombre(sublimacion.getNombre());
        response.setCombinacion(sublimacion.getCombinacion());
        response.setNivelMaximo(sublimacion.getNivelMaximo());
        response.setEfecto(sublimacion.getEfecto());
        response.setCategoria(sublimacion.getCategoria());
        return  response;
    }

    public List<SublimacionResponse>findAll(){
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    public SublimacionResponse findById(Long id){
        Sublimacion sublimacion = repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND , "Sublimacion no encontrada QQ" + id));
        return mapToResponse(sublimacion);
    }

    public List<SublimacionResponse> findByCombinacion(String combinacion){
        return  repository.findByCombinacion(combinacion.toLowerCase())
                .stream()
                .map(this:: mapToResponse)
                .toList();
    }

    public List<SublimacionResponse> findByCategoria(Categoria categoria){
        return repository.findByCategoria(categoria)
                .stream()
                .map(this:: mapToResponse)
                .toList();
    }

    public void deleteById(Long id){
        if (!repository.existsById(id)) {
            throw  new ResponseStatusException(HttpStatus.NOT_FOUND ,"Sublimacion no encontrada QQ" + id);
        }
        repository.deleteById(id);
    }

    public void deleteAll(){
        if (repository.count() == 0) {
            throw  new RuntimeException("No hay sublimaciones QQ");
        }
        repository.deleteAll();
    }



}
