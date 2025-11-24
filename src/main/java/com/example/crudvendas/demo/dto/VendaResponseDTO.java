package com.example.crudvendas.demo.dto;

import java.util.Set;

public class VendaResponseDTO {
    private Long id;
    private String nomeCliente;
    private Set<String> produtos; // Lista de nomes dos produtos

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public Set<String> getProdutos() { return produtos; }
    public void setProdutos(Set<String> produtos) { this.produtos = produtos; }
}