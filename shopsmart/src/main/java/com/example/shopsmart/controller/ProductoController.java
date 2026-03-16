package com.example.shopsmart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopsmart.models.entities.Producto;
import com.example.shopsmart.models.request.AgregarProducto;
import com.example.shopsmart.services.ProductoService;

@RequestMapping("/productos") // La ruta base para este controlador será localhost:8080/productos
@RestController
public class ProductoController {
    
    @Autowired
    private ProductoService productoService;

    @GetMapping("")
    public List<Producto> obtenerTodosLosProductos() {
        return productoService.obtenerTodosLosProductos();
    }
    @GetMapping("/{id}") // Ruta para obtener un producto por ID: localhost:8080/productos/1
    public Producto obtenerProductoPorId(@PathVariable int id) {
        return productoService.obtenerProductoPorId(id);
    }

    @PostMapping("")
    public Producto agregarProducto(@RequestBody AgregarProducto nuevo) { 
        return productoService.agregarProducto(nuevo);
    }
    
}
