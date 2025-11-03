package Atividade;

import java.util.*;

public class Questao17 {
    public static void main(String[] args) {
        TreeSet<Integer> numerosTreeSet = new TreeSet<>(Arrays.asList(5, 2, 9, 3, 7)); // garantem ordem de elementos
        HashSet<Integer> numerosHashSet = new HashSet<>(Arrays.asList(5, 2, 9, 3, 7)); // não garantem ordem de elementos, pode aparecer em qualquer ordem
        System.out.println(numerosTreeSet);
        System.out.println(numerosHashSet);
    }
}
