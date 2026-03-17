package com.example.shopsmart.models.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ActualizarCliente {
    @NotBlank
    private int id;
    @NotBlank
    private String nombre;
    @NotBlank
    private String email;
}
