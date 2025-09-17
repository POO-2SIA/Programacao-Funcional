package ex02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Empregado empregado1 = new Empregado("Lucas", 5, 10);
        Empregado empregado2 = new Empregado("Jhow", 2, 20);
        Empregado empregado3 = new Empregado("Flávia", 8, 30);

        List<Empregado> listaEmpregados = new ArrayList<>();
        listaEmpregados.add(empregado1);
        listaEmpregados.add(empregado2);
        listaEmpregados.add(empregado3);

        //Filtro lógico
        Predicate<Empregado> filtro = empregado -> empregado.anosExperiencia() >= 5;
        //O Predicate serve para substituir um filtro lógico de uma operação. Quando os testes lógicos ficam muito extensos,
        //pode se tornar difícil de entender, então podemos utilizar o Predicate, montar um bloco de testes lógicos e utilizar
        //no operador ternário dentro do fluxo

        // Function para referenciar o método getNome()
        Function<Empregado, String> function = Empregado :: nome;
        //O Function pode ser utilizado para substituir essa coleta do nome, muito utilizado para casos em que as linhas estão
        //maiores PORÉM no nosso caso não faz muito sentido
/*
        listaEmpregados.stream()
//                .map(empregado -> new Empregado(empregado.nome(), empregado.anosExperiencia(), empregado.anosExperiencia() >= 5 ? empregado.salario() * 1.2 : empregado.salario() *  1.1 ))
                .map(empregado -> new Empregado(empregado.nome(), empregado.anosExperiencia(), empregado.salario() * (empregado.anosExperiencia() >= 5 ?  1.2 : 1.1)))
                .sorted(Comparator.comparing(Empregado :: nome))
                .forEach(System.out::println);*/

        listaEmpregados.stream()
//                .map(empregado -> new Empregado(empregado.nome(), empregado.anosExperiencia(), empregado.anosExperiencia() >= 5 ? empregado.salario() * 1.2 : empregado.salario() *  1.1 ))
                .map(empregado -> new Empregado(empregado.nome(), empregado.anosExperiencia(), empregado.salario() * (filtro.test(empregado) ?  1.2 : 1.1)))
                .sorted(Comparator.comparing(function))
                .forEach(System.out::println);
    }
}
