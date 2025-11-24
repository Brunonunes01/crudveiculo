package com.example.crudvendas.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduto;

    private String nomeProduto; // O getter vai gerar getNomeProduto()

    private BigDecimal preco; // Usando BigDecimal para evitar erros de conversão

    private Integer estoque;

    public Produto() {
    }

    public Produto(String nomeProduto, BigDecimal preco, Integer estoque) {
        this.nomeProduto = nomeProduto;
        this.preco = preco;
        this.estoque = estoque;
    }

    // =================================================================
    // GETTERS E SETTERS OBRIGATÓRIOS
    // =================================================================

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}