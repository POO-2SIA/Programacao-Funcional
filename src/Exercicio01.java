import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Exercicio01 {
    public static void main(String[] args) {
        String[] lista = {"Allan", "Alisson", "Lucas", "Matheus", "Alessandra"};
        List<String> arrayList = Arrays.asList(lista); //Conversão de vetor para List

        /*arrayList.stream().filter(nome -> nome.startsWith("A"))
                .map(nome -> nome.toUpperCase())
                .forEach(System.out::println);*/

        arrayList.stream().filter(nome -> nome.startsWith("A"))
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
