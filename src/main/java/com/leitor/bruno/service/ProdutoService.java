package com.leitor.bruno.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.leitor.bruno.models.Produto;
import com.leitor.bruno.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    // Criar produto
    public Produto criarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    // Listar todos produtos
    public List<Produto> listaProdutos() {
        return produtoRepository.findAll();
    }

    // Listar produtos por data
    public List<Produto> listarPorData(LocalDate data) {
        return produtoRepository.findByValidade(data);
    }

    // Listar produtos por categoria
    public List<Produto> listarPorCategoria(String categoria) {
        return produtoRepository.findAll()
                .stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    // Atualizar produto
    public Produto atualizarProduto(Long id, Produto novoProduto) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produto.setNome(novoProduto.getNome());
                    produto.setCodigo(novoProduto.getCodigo());
                    produto.setQuantidade(novoProduto.getQuantidade());
                    produto.setValidade(novoProduto.getValidade());
                    produto.setCategoria(novoProduto.getCategoria()); // Atualizar categoria
                    return produtoRepository.save(produto);
                })
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));
    }

    // Deletar produto
    public void deletarProduto(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado com id: " + id);
        }
        produtoRepository.deleteById(id);
    }

    // Listar produtos entre datas (opcional)
    public List<Produto> listarEntreDatas(LocalDate inicio, LocalDate fim) {
        return produtoRepository.findByValidadeBetween(inicio, fim);
    }
}
