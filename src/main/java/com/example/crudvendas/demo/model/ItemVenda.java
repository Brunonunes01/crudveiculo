package com.example.crudvendas.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "item_venda") // Nome da tabela no banco
public class ItemVenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idItemVenda;

    private Integer quantidade;

    private BigDecimal precoUnitario; // Preço do produto no momento da compra

    // RELACIONAMENTO COM VENDA
    @ManyToOne
    @JoinColumn(name = "id_venda")
    private Venda venda;

    // RELACIONAMENTO COM PRODUTO
    @ManyToOne
    @JoinColumn(name = "id_produto")
    private Produto produto;

    public ItemVenda() {}

    // ------------------- Getters e Setters -------------------
    public Long getIdItemVenda() { return idItemVenda; }
    public void setIdItemVenda(Long idItemVenda) { this.idItemVenda = idItemVenda; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }

    public Venda getVenda() { return venda; }
    public void setVenda(Venda venda) { this.venda = venda; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }
}