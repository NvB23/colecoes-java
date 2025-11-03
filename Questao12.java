package Atividade;

import java.util.Arrays;
import java.util.LinkedList;

public class Questao12 {
    public static void main(String[] args) {
        LinkedList<Integer> numeros = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
        numeros.addFirst(0);
        numeros.addLast(6);

        System.out.println(numeros);
    }
}
