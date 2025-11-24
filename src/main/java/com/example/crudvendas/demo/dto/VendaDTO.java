package com.example.crudvendas.demo.dto;

import java.util.Set;

public class VendaDTO {
    private Long clienteId;
    private Set<Long> produtoIds;

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public Set<Long> getProdutoIds() { return produtoIds; }
    public void setProdutoIds(Set<Long> produtoIds) { this.produtoIds = produtoIds; }
}