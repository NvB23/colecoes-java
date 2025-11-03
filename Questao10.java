package Atividade;

import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class Questao10 {
    public static void main(String[] args) {
        TreeMap<String, Integer> mapeador = new TreeMap<>();
        mapeador.put("Naum", 18);
        mapeador.put("Fulano", 19);
        mapeador.put("Ciclano", 20);
        mapeador.put("João", 21);
        mapeador.put("Maria", 21);

        System.out.println(mapeador);
    }
}
