package Atividade;

import java.util.ArrayList;
import java.util.Arrays;

public class Questao3 {
    public static void main(String[] args) {
    ArrayList<String> numeros = new ArrayList<>(Arrays.asList("maçã", "banana", "laranja", "abacaxi"));
        if (numeros.contains("banana")) {
            int indice = numeros.indexOf("banana");
            System.out.printf("A lista contém banana na posição %d.", indice);
        } else {
            System.out.println("A lista não contém banana.");
        }
    }
}
