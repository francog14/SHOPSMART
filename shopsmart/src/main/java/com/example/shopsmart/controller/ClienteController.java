package com.example.shopsmart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopsmart.models.entities.Cliente;
import com.example.shopsmart.models.request.ActualizarCliente;
import com.example.shopsmart.models.request.AgregarCliente;
import com.example.shopsmart.services.ClienteService;




@RequestMapping("/clientes") // La ruta base para este controlador será localhost:8080/clientes
@RestController
public class ClienteController {
    
    @Autowired
    private ClienteService clienteService;

    @GetMapping("")
    public List<Cliente> obtenerTodosLosClientes() {
        return clienteService.obtenerTodosLosClientes();
    }
    @GetMapping("/{id}") // Ruta para obtener un cliente por ID: localhost:8080/clientes/1
    public Cliente obtenerClientePorId(@PathVariable int id) {
        return clienteService.obtenerClientePorId(id);
    }

    @PostMapping("")
    public Cliente agregarCliente(@RequestBody AgregarCliente nuevo) { 
        return clienteService.agregarCliente(nuevo);
    }
    
    @PutMapping("")
    public Cliente actualizarCliente(@RequestBody ActualizarCliente actualizar) {
        return clienteService.actualizarCliente(actualizar);
    }

    @DeleteMapping("/{id}") // Ruta para eliminar un cliente por ID: localhost:8080/clientes/1
    public String eliminarCliente(@PathVariable int id) {
        return clienteService.eliminarCliente(id);
    }
}

