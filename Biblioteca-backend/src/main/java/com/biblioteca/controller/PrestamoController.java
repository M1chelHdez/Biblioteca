package com.biblioteca.controller;

import com.biblioteca.dto.request.PrestamoCreateRequest;
import com.biblioteca.dto.response.PrestamoResponse;
import com.biblioteca.mapper.PrestamoMapper;
import com.biblioteca.service.PrestamoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService service;

    public PrestamoController(PrestamoService service) { this.service = service; }

    @GetMapping
    public List<PrestamoResponse> list() {
        return service.list();
    }

    @PostMapping
    public ResponseEntity<Void> prestar(@Valid @RequestBody PrestamoCreateRequest req) {
        service.prestar(req);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/devolver")
    public ResponseEntity<Void> devolver(@PathVariable Long id) {
        service.devolver(id);
        return ResponseEntity.ok().build();
    }
}
