package com.biblioteca.service;

import com.biblioteca.dto.request.EstudianteCreateRequest;
import com.biblioteca.dto.response.EstudianteResponse;
import com.biblioteca.exception.NotFoundException;
import com.biblioteca.mapper.EstudianteMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {
    private final EstudianteMapper mapper;

    public EstudianteService(EstudianteMapper mapper) { this.mapper = mapper; }

    public List<EstudianteResponse> list(String search) {
        return mapper.findAll(search);
    }

    public EstudianteResponse get(Long id) {
        EstudianteResponse r = mapper.findById(id);
        if (r == null) throw new NotFoundException("Estudiante no existe: " + id);
        return r;
    }

    public void create(EstudianteCreateRequest req) {
        mapper.insert(req.getMatricula(), req.getNombre(), req.getEmail());
    }
}
