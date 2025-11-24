package com.example.crudvendas.demo.controller;

import com.example.crudvendas.demo.model.*;
import com.example.crudvendas.demo.repository.ClienteRepository;
import com.example.crudvendas.demo.repository.ProdutoRepository;
import com.example.crudvendas.demo.repository.VendaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.Set;

@Controller
public class ViewController {

    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final VendaRepository vendaRepository;

    public ViewController(ClienteRepository clienteRepository,
                          ProdutoRepository produtoRepository,
                          VendaRepository vendaRepository) {
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.vendaRepository = vendaRepository;
    }

    // LOGIN
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // DASHBOARD
    @GetMapping({"/", "/index"})
    public String dashboard() {
        return "index";
    }

    // --- CLIENTES ---
    @GetMapping("/clientes/lista")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll());
        return "cliente_lista";
    }

    @GetMapping("/clientes/form")
    public String formCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "cliente_form";
    }

    @PostMapping("/clientes/form")
    public String salvarCliente(@ModelAttribute Cliente cliente) {
        clienteRepository.save(cliente);
        return "redirect:/clientes/lista";
    }

    @GetMapping("/clientes/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("cliente", cliente);
        return "cliente_form";
    }

    @GetMapping("/clientes/deletar/{id}")
    public String deletarCliente(@PathVariable Long id, RedirectAttributes attributes) {
        try {
            clienteRepository.deleteById(id);
            attributes.addFlashAttribute("mensagem", "Cliente excluído com sucesso!");
        } catch (Exception e) {
            attributes.addFlashAttribute("erro", "ERRO: Não é possível excluir o cliente pois ele possui vendas registradas!");
        }
        return "redirect:/clientes/lista";
    }

    // --- PRODUTOS ---
    @GetMapping("/produtos/lista")
    public String listarProdutos(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        return "produto_lista";
    }

    @GetMapping("/produtos/form")
    public String formProduto(Model model) {
        model.addAttribute("produto", new Produto());
        return "produto_form";
    }

    @PostMapping("/produtos/form")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/produtos/lista";
    }

    @GetMapping("/produtos/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("produto", produto);
        return "produto_form";
    }

    @GetMapping("/produtos/deletar/{id}")
    public String deletarProduto(@PathVariable Long id, RedirectAttributes attributes) {
        try {
            produtoRepository.deleteById(id);
            attributes.addFlashAttribute("mensagem", "Produto excluído com sucesso!");
        } catch (Exception e) {
            attributes.addFlashAttribute("erro", "ERRO: Não é possível excluir este produto pois ele já foi vendido!");
        }
        return "redirect:/produtos/lista";
    }

    // --- VENDAS ---
    @GetMapping("/vendas/lista")
    public String listarVendas(Model model) {
        model.addAttribute("vendas", vendaRepository.findAll());
        return "venda_lista";
    }

    @GetMapping("/vendas/form")
    public String formVenda(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("produtos", produtoRepository.findAll());
        return "venda_form";
    }

    @PostMapping("/vendas/form")
    public String salvarVenda(@RequestParam Long clienteId,
                              @RequestParam(value = "produtoIds", required = false) Set<Long> produtoIds,
                              @RequestParam("formaPagamento") FormaPagamento formaPagamento,
                              RedirectAttributes attributes) {
        try {
            Cliente cliente = clienteRepository.findById(clienteId)
                    .orElseThrow(() -> new IllegalArgumentException("Cliente inválido"));

            Venda venda = new Venda();
            venda.setCliente(cliente);
            venda.setFormaPagamento(formaPagamento);

            BigDecimal totalCalculado = BigDecimal.ZERO;

            if (produtoIds != null && !produtoIds.isEmpty()) {
                for (Long id : produtoIds) {
                    Produto produto = produtoRepository.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Produto inválido"));

                    if (produto.getEstoque() <= 0) {
                        throw new RuntimeException("Produto sem estoque: " + produto.getNomeProduto());
                    }

                    ItemVenda item = new ItemVenda();
                    item.setProduto(produto);
                    item.setVenda(venda);
                    item.setQuantidade(1);

                    BigDecimal preco = produto.getPreco();
                    if (preco == null) preco = BigDecimal.ZERO;
                    item.setPrecoUnitario(preco);

                    produto.setEstoque(produto.getEstoque() - 1);

                    venda.getItens().add(item);
                    totalCalculado = totalCalculado.add(preco);
                }
            } else {
                throw new RuntimeException("Selecione pelo menos um produto!");
            }

            venda.setTotalVenda(totalCalculado);
            vendaRepository.save(venda);

            attributes.addFlashAttribute("mensagem", "Venda realizada com sucesso!");

        } catch (Exception e) {
            attributes.addFlashAttribute("erro", "Erro ao realizar venda: " + e.getMessage());
            return "redirect:/vendas/form";
        }

        return "redirect:/vendas/lista";
    }

    @GetMapping("/vendas/deletar/{id}")
    public String deletarVenda(@PathVariable Long id, RedirectAttributes attributes) {
        try {
            Venda venda = vendaRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Venda não encontrada"));

            for (ItemVenda item : venda.getItens()) {
                Produto produto = item.getProduto();
                produto.setEstoque(produto.getEstoque() + item.getQuantidade());
                produtoRepository.save(produto);
            }

            vendaRepository.deleteById(id);
            attributes.addFlashAttribute("mensagem", "Venda cancelada e produtos devolvidos ao estoque!");

        } catch (Exception e) {
            attributes.addFlashAttribute("erro", "Erro ao excluir a venda: " + e.getMessage());
        }
        return "redirect:/vendas/lista";
    }
}