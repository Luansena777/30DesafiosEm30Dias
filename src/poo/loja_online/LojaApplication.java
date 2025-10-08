package poo.loja_online;

import poo.loja_online.model.Produto;
import poo.loja_online.service.ProdutoService;

public class LojaApplication {
    public static void main(String[] args) {
        ProdutoService produtoService = new ProdutoService();

        Produto p1 = new Produto("Headset Gamer Sem Fio Logitech G435",
                "Lightspeed e Bluetooth, Dolby Atmos, USB, PC, PS4, PS5, Mobile, Drivers 40mm, Preto | Play never ends. Você joga, reproduz músicas e se diverte com amigos",
                399.99D, 5);

        Produto p2 = new Produto("Notebook Asus Vivobook 15 X1504va", "Intel Core i5 1334u 4gb Ram 256gb SSD Linux Keepos Tela 15,6\" LED Fhd Silver - Nj1726",
                2159D, 15);

        produtoService.criarProduto(p1);
        produtoService.criarProduto(p2);

        produtoService.atualizarProduto(p1.getId(), "Lightspeed e Bluetooth", 255.99, 3);

        System.out.println(produtoService.exibirTodosProdutos());
    }
}
