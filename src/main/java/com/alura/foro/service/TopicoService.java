package com.alura.foro.service;

import com.alura.foro.model.Topico;
import com.alura.foro.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository repository;

    public Topico crear(Topico topico) {

        if (repository.existsByTituloAndMensaje(topico.getTitulo(), topico.getMensaje())) {
            throw new RuntimeException("Tópico duplicado");
        }

        topico.setFechaCreacion(LocalDateTime.now());
        return repository.save(topico);
    }

    public List<Topico> listar() {
        return repository.findAll();
    }

    public Topico obtener(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Topico actualizar(Long id, Topico datos) {
        Topico t = obtener(id);
        t.setTitulo(datos.getTitulo());
        t.setMensaje(datos.getMensaje());
        return repository.save(t);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}