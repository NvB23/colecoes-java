package Atividade;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Questao4 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(6, 3, 7, 0 , 60));
        Collections.sort(numeros);
        System.out.println(numeros);
    }
}