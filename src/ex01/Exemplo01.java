package ex01;

import java.util.stream.IntStream;

public class Exemplo01 {
    public static void main(String[] args) {
        int[] vetor = {3, 4, 1, 7, 8};

        IntStream fluxo = IntStream.of(vetor);

        // Filtragem dos números ímpares
        //fluxo.filter(valor -> valor % 2 != 0).forEach(valor -> System.out.println(valor));
        //fluxo.filter(valor -> valor % 2 != 0).forEach(System.out :: println);
        //O filter FILTRA os valores, nesse caso, retorna os números ímpares

        // a -> é chamada de lambda (arrow function)

        // Filtragem dos números pares e após triplicar cada número
        /*fluxo.filter(valor -> valor % 2 == 0)
                .map(valor -> valor * 3)
                .forEach(System.out::println);*/
        //O map realiza modificações nos elementos do vetor

        // Soma dos elementos usando reduce()
        /*int soma = fluxo.reduce(0, (total, i) -> total + i);
        System.out.println(soma);*/
    }
}
