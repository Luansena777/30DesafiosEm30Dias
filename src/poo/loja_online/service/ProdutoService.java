package poo.loja_online.service;

import poo.loja_online.exception.ProdutoException;
import poo.loja_online.exception.ProdutoNotFoundException;
import poo.loja_online.model.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProdutoService {
    private List<Produto> produtosList = new ArrayList<>();

    public Produto criarProduto(Produto produto) {
        if (existsProduto(produto)) throw new ProdutoException("Produto já criado no sistema.");
        produtosList.add(produto);
        return produto;
    }

    public void removerProduto(Long id) {
        Produto deletedProduto = buscarProdutoById(id);
        produtosList.remove(deletedProduto);
    }

    public Produto atualizarProduto(Long id, String newDescricao, double newPreco, int newQuantidade) {
        Produto p = buscarProdutoById(id);
        p.setDescricao(newDescricao);
        p.setPreco(newPreco);
        p.setQuantidade(newQuantidade);
        System.out.println("Produto atualizado com sucesso!");
        return p;
    }

    public List<Produto> exibirTodosProdutos() {
        if (produtosList.isEmpty()) {
            System.out.println("Não há produtos para exibir.");
        }
        return Collections.unmodifiableList(produtosList);
    }

    private boolean existsProduto(Produto p) {
        for (Produto produto : produtosList) {
            if (produto.equals(p)) {
                return true;
            }
        }
        return false;
    }

    private Produto buscarProdutoById(Long id) {
        for (Produto p : produtosList) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        throw new ProdutoNotFoundException("Produto não encontrado com id " + id);
    }
}
