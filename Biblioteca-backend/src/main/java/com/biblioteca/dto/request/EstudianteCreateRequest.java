package com.biblioteca.dto.request;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class EstudianteCreateRequest {
    @NotBlank @Size(max = 30)
    private String matricula;
    @NotBlank
    @Size(max = 120)
    private String nombre;
    @Email
    @Size(max = 120)
    private String email;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
