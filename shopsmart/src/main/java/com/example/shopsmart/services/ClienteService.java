package com.example.shopsmart.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.shopsmart.models.entities.Cliente;
import com.example.shopsmart.models.request.ActualizarCliente;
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
// Método para eliminar un cliente por su ID

    public String eliminarCliente(int id) {
     if (clienteRepository.existsById(id)) {
        clienteRepository.deleteById(id);
        return "Cliente eliminado con éxito."; 
    }else{
    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado ");
}
}
// Método para actualizar un cliente existente
    public Cliente actualizarCliente(ActualizarCliente actualizar){
        Cliente cliente = clienteRepository.findById(actualizar.getId()).orElse(null);
        if (cliente == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " );
        }else{
            cliente.setId(actualizar.getId());
            cliente.setNombre(actualizar.getNombre());
            cliente.setEmail(actualizar.getEmail());
            return clienteRepository.save(cliente);
        }

    }
}