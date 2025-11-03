package Atividade;

import java.util.ArrayList;
import java.util.Arrays;

public class Questao1 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(10,20, 30, 40, 50));
        for (int i = 0; i < numeros.size(); i++) {
            System.out.println(numeros.get(i));
        }
    }
}
