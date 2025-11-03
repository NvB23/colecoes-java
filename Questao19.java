package Atividade;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Questao19 {
    public static void main(String[] args) {
        ArrayList<Integer> numParteInicial = new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<Integer> numParteFinal = new ArrayList<>(Arrays.asList(4,5,6));

        ArrayList<Integer> juncao = new ArrayList<>(numParteInicial);

        juncao.addAll(numParteFinal);

        System.out.println(juncao);
    }
}
