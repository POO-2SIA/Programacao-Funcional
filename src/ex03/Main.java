package ex03;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> listaProdutos = new ArrayList<>();
        listaProdutos.add(new Produto("Bola", 20, "Esporte"));
        listaProdutos.add(new Produto("Camiseta", 10, "Vestuário"));
        listaProdutos.add(new Produto("Calça", 15, "Vestuário"));
        listaProdutos.add(new Produto("Teclado", 1500, "Eletrônico"));
        listaProdutos.add(new Produto("Monitor", 2000, "Eletrônico"));
        listaProdutos.add(new Produto("Mouse", 1000, "Eletrônico"));

        List<String> listaString = new ArrayList<>();
        listaProdutos.stream().filter(produto -> produto.preco() > 1000)
                .map(produto ->(new Produto(produto.nome().toUpperCase(), produto.preco() * 0.9, produto.categoria())))
                .forEach(System.out::println);
    }


}
