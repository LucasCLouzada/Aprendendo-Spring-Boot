package com.example.meu_primeiro_spring_boot.repository;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.meu_primeiro_spring_boot.model.Produto;
import com.example.meu_primeiro_spring_boot.exceptions.RecursoNaoEncontradoException;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService (ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
    
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com id: " + id));
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id) {

        if(produtoRepository.existsById(id)){
            throw new RecursoNaoEncontradoException("Produto não encontrado com id: " + id);
        }
        produtoRepository.deleteById(id);
    }
}
