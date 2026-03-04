package com.example.forohub.controller;

import com.example.forohub.domain.topico.Topico;
import com.example.forohub.domain.topico.TopicoRepository;
import com.example.forohub.domain.topico.dto.DatosActualizarTopico;
import com.example.forohub.domain.topico.dto.DatosDetalleTopico;
import com.example.forohub.domain.topico.dto.DatosRegistroTopico;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    // Crear
    @PostMapping
    @Transactional
    public ResponseEntity<?> registrar(@RequestBody @Valid DatosRegistroTopico datos) {

        if (repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().body("El tópico ya existe");
        }

        Topico topico = new Topico(
                null,
                datos.titulo(),
                datos.mensaje(),
                LocalDateTime.now(),
                "ABIERTO",
                datos.autor(),
                datos.curso()
        );

        repository.save(topico);

        return ResponseEntity
                .created(URI.create("/topicos/" + topico.getId()))
                .build();
    }

    // Listar
    @GetMapping
    public List<DatosDetalleTopico> listar() {

        return repository.findAll()
                .stream()
                .map(t -> new DatosDetalleTopico(
                        t.getId(),
                        t.getTitulo(),
                        t.getMensaje(),
                        t.getFechaCreacion(),
                        t.getStatus(),
                        t.getAutor(),
                        t.getCurso()
                ))
                .toList();
    }

    // Detalle
    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> detalle(@PathVariable Long id) {

        return repository.findById(id)
                .map(t -> ResponseEntity.ok(
                        new DatosDetalleTopico(
                                t.getId(),
                                t.getTitulo(),
                                t.getMensaje(),
                                t.getFechaCreacion(),
                                t.getStatus(),
                                t.getAutor(),
                                t.getCurso()
                        )
                ))
                .orElse(ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{id}") @Transactional public ResponseEntity<?> actualizar( @PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        var optional = repository.findById(id);

        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Topico topico = optional.get();

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());
        topico.setStatus(datos.status());

        return ResponseEntity.ok().build();
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}