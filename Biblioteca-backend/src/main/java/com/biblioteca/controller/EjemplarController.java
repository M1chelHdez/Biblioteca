package com.biblioteca.controller;

import com.biblioteca.dto.request.EjemplarCreateRequest;
import com.biblioteca.dto.response.EjemplarResponse;
import com.biblioteca.service.EjemplarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/ejemplares")
public class EjemplarController {

    private final EjemplarService service;

    public EjemplarController(EjemplarService service) {
        this.service = service;
    }

    @GetMapping("/libro/{libroId}")
    public List<EjemplarResponse> listByLibro(@PathVariable Long libroId) {
        return service.listByLibro(libroId);
    }

    @GetMapping("/disponibles")
    public List<EjemplarResponse> disponibles() {
        return service.listDisponibles();
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody EjemplarCreateRequest req) {
        service.create(req);
        return ResponseEntity.ok().build();
    }
}
