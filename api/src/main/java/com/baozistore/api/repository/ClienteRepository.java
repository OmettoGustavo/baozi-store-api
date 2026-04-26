package com.baozistore.api.repository;

import com.baozistore.api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Aqui o Spring já disponibiliza métodos como: save(), findAll(), findById(), deleteById()
}