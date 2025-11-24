package com.example.crudvendas.demo.repository;

import com.example.crudvendas.demo.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
