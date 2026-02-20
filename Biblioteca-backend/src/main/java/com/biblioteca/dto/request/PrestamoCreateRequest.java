package com.biblioteca.dto.request;

import javax.validation.constraints.NotNull;

public class PrestamoCreateRequest {
    @NotNull
    private Long libroId;

    @NotNull
    private Long estudianteId;

    public Long getLibroId() { return libroId; }
    public void setLibroId(Long libroId) { this.libroId = libroId; }

    public Long getEstudianteId() { return estudianteId; }
    public void setEstudianteId(Long estudianteId) { this.estudianteId = estudianteId; }
}
