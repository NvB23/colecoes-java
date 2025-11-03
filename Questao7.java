package Atividade;

import java.util.Arrays;
import java.util.HashSet;

public class Questao7 {
    public static void main(String[] args) {
        HashSet<Integer> numeros = new HashSet<>(Arrays.asList(5, 10, 15, 20, 25));
        if (numeros.contains(15)) System.out.println("15 está presente.");
        else System.out.println("15 não está presente");
    }
}
