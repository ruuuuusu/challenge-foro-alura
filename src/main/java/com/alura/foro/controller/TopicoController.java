package com.alura.foro.controller;

import com.alura.foro.model.Topico;
import com.alura.foro.service.TopicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;

    @PostMapping
    public Topico crear(@RequestBody Topico topico) {
        return service.crear(topico);
    }

    @GetMapping
    public List<Topico> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Topico obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public Topico actualizar(@PathVariable Long id, @RequestBody Topico datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}