package com.example.crudvendas.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "venda")
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVenda;

    private LocalDateTime dataVenda = LocalDateTime.now();

    private BigDecimal totalVenda = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itens = new ArrayList<>();

    public Venda() {}

    // Método auxiliar para setar produtos vindo do Controller
    public void setProdutos(Set<Produto> produtosSelecionados) {
        if (this.itens == null) {
            this.itens = new ArrayList<>();
        } else {
            this.itens.clear();
        }

        if (produtosSelecionados != null) {
            for (Produto p : produtosSelecionados) {
                ItemVenda item = new ItemVenda();
                item.setProduto(p);
                item.setVenda(this);
                item.setQuantidade(1);

                if (p.getPreco() != null) {
                    item.setPrecoUnitario(BigDecimal.valueOf(p.getPreco().doubleValue()));
                } else {
                    item.setPrecoUnitario(BigDecimal.ZERO);
                }

                this.itens.add(item);
            }
        }
    }

    // Getters e Setters
    public Long getIdVenda() { return idVenda; }
    public void setIdVenda(Long idVenda) { this.idVenda = idVenda; }

    public LocalDateTime getDataVenda() { return dataVenda; }
    public void setDataVenda(LocalDateTime dataVenda) { this.dataVenda = dataVenda; }

    public BigDecimal getTotalVenda() { return totalVenda; }
    public void setTotalVenda(BigDecimal totalVenda) { this.totalVenda = totalVenda; }

    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(FormaPagamento formaPagamento) { this.formaPagamento = formaPagamento; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<ItemVenda> getItens() { return itens; }
    public void setItens(List<ItemVenda> itens) { this.itens = itens; }
}