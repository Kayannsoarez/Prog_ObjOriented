package generico;

import java.util.ArrayList;
import java.util.List;

// Exercício 1: não é possível instanciar um array de classe genérica com tamanho
public class ArrayGenerico {

    public static void main(String[] args) {

        // A linha abaixo não compila:
        //     Sample<String>[] a = new Sample<String>[10];
        //     error: generic array creation
        // Um array precisa conhecer o tipo dos seus elementos durante a execução, mas o Java
        // apaga o tipo genérico (String) ao compilar.

        // Alternativa: uma lista, que mantém a verificação do tipo pelo compilador
        List<Sample<String>> lista = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Sample<String> sample = new Sample<>();
            sample.setData("Texto " + i);
            lista.add(sample);
        }
        for (Sample<String> sample : lista) {
            System.out.println(sample.getData());
        }
    }
}
