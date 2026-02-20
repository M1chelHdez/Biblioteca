package com.biblioteca.service;

import com.biblioteca.dto.request.EjemplarCreateRequest;
import com.biblioteca.dto.response.EjemplarResponse;
import com.biblioteca.exception.BusinessException;
import com.biblioteca.exception.NotFoundException;
import com.biblioteca.mapper.EjemplarMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EjemplarService {
    private final EjemplarMapper mapper;

    public EjemplarService(EjemplarMapper mapper) { this.mapper = mapper; }

    public List<EjemplarResponse> listByLibro(Long libroId) {
        if (mapper.existsLibro(libroId) == 0) throw new NotFoundException("Libro no existe: " + libroId);
        return mapper.findByLibroId(libroId);
    }

    public void create(EjemplarCreateRequest req) {
        if (mapper.existsLibro(req.getLibroId()) == 0) throw new NotFoundException("Libro no existe: " + req.getLibroId());
        mapper.insert(req.getLibroId(), req.getCodigo());
    }

    public void cambiarEstado(Long ejemplarId, String estado) {
        if (mapper.existsById(ejemplarId) == 0) throw new NotFoundException("Ejemplar no existe: " + ejemplarId);
        if (!"DISPONIBLE".equals(estado) && !"PRESTADO".equals(estado)) {
            throw new BusinessException("Estado inválido: " + estado);
        }
        mapper.updateEstado(ejemplarId, estado);
    }

    public List<EjemplarResponse> listDisponibles() {
        return mapper.findDisponibles();
    }
}
