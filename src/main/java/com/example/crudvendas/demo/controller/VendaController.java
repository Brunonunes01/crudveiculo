package com.example.crudvendas.demo.controller;

import com.example.crudvendas.demo.dto.VendaResponseDTO;
import com.example.crudvendas.demo.dto.VendaDTO;
import com.example.crudvendas.demo.model.Cliente;
import com.example.crudvendas.demo.model.Produto;
import com.example.crudvendas.demo.model.Venda;
import com.example.crudvendas.demo.repository.ClienteRepository;
import com.example.crudvendas.demo.repository.ProdutoRepository;
import com.example.crudvendas.demo.repository.VendaRepository;

import org.springframework.web.bind.annotation.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/vendas") // Mudei para /api/vendas para não conflitar com o front
public class VendaController {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public VendaController(VendaRepository vendaRepository,
                           ClienteRepository clienteRepository,
                           ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Venda criar(@RequestBody VendaDTO vendaDTO) {
        Cliente cliente = clienteRepository.findById(vendaDTO.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Set<Produto> produtos = new HashSet<>();

        if (vendaDTO.getProdutoIds() != null) {
            for (Long produtoId : vendaDTO.getProdutoIds()) {
                Produto produto = produtoRepository.findById(produtoId)
                        .orElseThrow(() -> new RuntimeException("Produto não encontrado: " + produtoId));
                produtos.add(produto);
            }
        }

        Venda venda = new Venda();
        venda.setCliente(cliente);
        venda.setProdutos(produtos); // Usa o método auxiliar que criamos

        return vendaRepository.save(venda);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        vendaRepository.deleteById(id);
    }

    @GetMapping
    public List<VendaResponseDTO> listar() {
        List<Venda> vendas = vendaRepository.findAll();
        return vendas.stream().map(this::converterParaDTO).toList();
    }

    @GetMapping("/{id}")
    public VendaResponseDTO buscar(@PathVariable Long id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada"));
        return converterParaDTO(venda);
    }

    private VendaResponseDTO converterParaDTO(Venda venda) {
        VendaResponseDTO dto = new VendaResponseDTO();
        dto.setId(venda.getIdVenda());

        if (venda.getCliente() != null) {
            dto.setNomeCliente(venda.getCliente().getNomeCliente());
        }

        Set<String> nomesProdutos = venda.getItens().stream()
                .map(item -> item.getProduto().getNomeProduto())
                .collect(Collectors.toSet());

        dto.setProdutos(nomesProdutos);

        return dto;
    }
}