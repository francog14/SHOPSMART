package com.example.shopsmart.models.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AgregarCliente {
    @NotBlank
    private String nombre;
    private String email;
 
}
