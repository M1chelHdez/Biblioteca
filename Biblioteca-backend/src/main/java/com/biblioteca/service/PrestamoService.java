package com.biblioteca.service;

import com.biblioteca.dto.request.PrestamoCreateRequest;
import com.biblioteca.dto.response.PrestamoResponse;
import com.biblioteca.exception.BusinessException;
import com.biblioteca.exception.NotFoundException;
import com.biblioteca.mapper.EjemplarMapper;
import com.biblioteca.mapper.EstudianteMapper;
import com.biblioteca.mapper.PrestamoMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {
    private final PrestamoMapper prestamoMapper;

    @Value("${app.prestamo.diasVencimiento:7}")
    private int diasVencimiento;

    @Value("${app.prestamo.maxPrestamosActivosPorEstudiante:3}")
    private int maxPrestamos;

    public PrestamoService(PrestamoMapper prestamoMapper) {
        this.prestamoMapper = prestamoMapper;
    }

    public List<PrestamoResponse> list() {
        return prestamoMapper.list();
    }

    @Transactional
    public void prestar(PrestamoCreateRequest req) {
        Long libroId = req.getLibroId();
        Long estudianteId = req.getEstudianteId();

        if (estudianteId == null) throw new BusinessException("estudianteId es requerido");
        if (libroId == null) throw new BusinessException("libroId es requerido");

        if (prestamoMapper.existsEstudiante(estudianteId) == 0) {
            throw new NotFoundException("Estudiante no existe: " + estudianteId);
        }
        if (prestamoMapper.existsLibro(libroId) == 0) {
            throw new NotFoundException("Libro no existe: " + libroId);
        }

        int activos = prestamoMapper.countActivosByEstudiante(estudianteId);
        if (activos >= maxPrestamos) {
            throw new BusinessException("El estudiante alcanzó el límite de préstamos activos (" + maxPrestamos + ")");
        }

        prestamoMapper.insert(libroId, estudianteId, diasVencimiento);
    }

    @Transactional
    public void devolver(Long prestamoId) {
        if (prestamoMapper.existsById(prestamoId) == 0) {
            throw new NotFoundException("Préstamo no existe: " + prestamoId);
        }

        String estado = prestamoMapper.getEstadoById(prestamoId);
        if (!"ACTIVO".equals(estado)) {
            throw new BusinessException("El préstamo no está activo (estado=" + estado + ")");
        }

        prestamoMapper.marcarDevuelto(prestamoId);
    }
}
