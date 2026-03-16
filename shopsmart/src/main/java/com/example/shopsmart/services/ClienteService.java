package com.example.shopsmart.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.shopsmart.models.entities.Cliente;
import com.example.shopsmart.models.request.AgregarCliente;
import com.example.shopsmart.repositories.ClienteRepository;

@Service
public class ClienteService {
    
    @Autowired
    private ClienteRepository clienteRepository;

// Método para obtener todos los clientes
    public List<Cliente> obtenerTodosLosClientes() {
        return clienteRepository.findAll();
    }

// Método para obtener un cliente por su ID
    public Cliente obtenerClientePorId(int id) {
    Cliente cliente = clienteRepository.findById(id).orElse(null);
    if (cliente == null) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " );
    }
    return cliente;
}


// Método para agregar un nuevo cliente
    public Cliente agregarCliente(AgregarCliente nuevo) {
        Cliente clienteNuevo = new Cliente();
        clienteNuevo.setNombre(nuevo.getNombre());
        clienteNuevo.setEmail(nuevo.getEmail());
        return clienteRepository.save(clienteNuevo);
    }

}
