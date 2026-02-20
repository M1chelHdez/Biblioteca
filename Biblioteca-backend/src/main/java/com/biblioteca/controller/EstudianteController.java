package com.biblioteca.controller;

import com.biblioteca.dto.request.EstudianteCreateRequest;
import com.biblioteca.dto.response.EstudianteResponse;
import com.biblioteca.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService service) { this.service = service; }

    @GetMapping
    public List<EstudianteResponse> list(@RequestParam(value = "search", required = false) String search) {
        return service.list(search);
    }

    @GetMapping("/{id}")
    public EstudianteResponse get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody EstudianteCreateRequest req) {
        service.create(req);
        return ResponseEntity.ok().build();
    }
}
