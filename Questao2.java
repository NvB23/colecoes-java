package Atividade;

import java.util.ArrayList;
import java.util.Arrays;

public class Questao2 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(10,20, 30, 40, 50));
        numeros.remove(2);
        System.out.println(numeros);
    }
}
