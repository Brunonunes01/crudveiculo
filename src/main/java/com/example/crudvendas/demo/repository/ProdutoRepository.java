package com.example.crudvendas.demo.repository;

import com.example.crudvendas.demo.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
