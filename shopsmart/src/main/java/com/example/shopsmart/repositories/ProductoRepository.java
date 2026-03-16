package com.example.shopsmart.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.shopsmart.models.entities.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    
}