package com.biblioteca.dto.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class LibroCreateRequest {
    @NotBlank @Size(max = 20)
    private String isbn;
    @NotBlank @Size(max = 200)
    private String titulo;
    @NotBlank
    @Size(max = 150)
    private String autor;
    @Size(max = 150)
    private String editorial;
    private Integer anio;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

}
