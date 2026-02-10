package com.DAMAccesoADatos.Practica_Spring.Controller;

import com.DAMAccesoADatos.Practica_Spring.Entity.Categoria;
import com.DAMAccesoADatos.Practica_Spring.Service.SublimacionService;
import com.DAMAccesoADatos.Practica_Spring.dto.SublimacionCreateRequest;
import com.DAMAccesoADatos.Practica_Spring.dto.SublimacionResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sublimaciones")
public class SublimacionController {

    private final SublimacionService service;

    public SublimacionController(SublimacionService service) {
        this.service = service;
    }



    @GetMapping
    public List<SublimacionResponse> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SublimacionResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }
    @GetMapping("/combinacion/{combinacion}")
    public List<SublimacionResponse> findByCombinacion(@PathVariable String combinacion){
        return service.findByCombinacion(combinacion);
    }
    @GetMapping("/categoria/{categoria}")
    public  List<SublimacionResponse> findByCategoria(@PathVariable Categoria categoria){
        return  service.findByCategoria(categoria);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SublimacionResponse create
            (@Valid @RequestBody SublimacionCreateRequest request){
        return service.create(request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id){
        service.deleteById(id);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAll(){
        service.deleteAll();
    }


}
