package com.biblioteca.controller;

import com.biblioteca.dto.request.LibroCreateRequest;
import com.biblioteca.dto.request.LibroUpdateRequest;
import com.biblioteca.dto.response.LibroResponse;
import com.biblioteca.service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    private final LibroService service;

    public LibroController(LibroService service) { this.service = service; }

    @GetMapping
    public List<LibroResponse> list(@RequestParam(value = "search", required = false) String search) {
        return service.list(search);
    }

    @GetMapping("/{id}")
    public LibroResponse get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody LibroCreateRequest req) {
        service.create(req);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody LibroUpdateRequest req) {
        service.update(id, req);
        return ResponseEntity.ok().build();
    }
}
