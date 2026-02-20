package com.biblioteca.service;

import com.biblioteca.dto.request.LibroCreateRequest;
import com.biblioteca.dto.request.LibroUpdateRequest;
import com.biblioteca.dto.response.LibroResponse;
import com.biblioteca.exception.NotFoundException;
import com.biblioteca.mapper.LibroMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {
    private final LibroMapper mapper;

    public LibroService(LibroMapper mapper) { this.mapper = mapper; }

    public List<LibroResponse> list(String search) {
        return mapper.findAll(search);
    }

    public LibroResponse get(Long id) {
        LibroResponse r = mapper.findById(id);
        if (r == null) throw new NotFoundException("Libro no existe: " + id);
        return r;
    }

    public void create(LibroCreateRequest req) {
        mapper.insert(req.getIsbn(), req.getTitulo(), req.getAutor(), req.getEditorial(), req.getAnio());
    }

    public void update(Long id, LibroUpdateRequest req) {
        if (mapper.existsById(id) == 0) throw new NotFoundException("Libro no existe: " + id);
        mapper.update(id, req.getTitulo(), req.getAutor(), req.getEditorial(), req.getAnio());
    }
}
