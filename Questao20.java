package Atividade;

import java.util.*;

public class Questao20 {
    public static void main(String[] args) {
        HashMap<Integer, String> mapeador = new HashMap<>();
        mapeador.put(1, "Segunda");
        mapeador.put(2, "Terça");
        mapeador.put(3, "Quarta");
        mapeador.put(4, "Quinta");
        mapeador.put(5, "Sexta");

        mapeador.replace(3, "Quarta-feira");

        System.out.println(mapeador);
    }
}
