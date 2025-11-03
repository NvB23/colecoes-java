package Atividade;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Stack;

public class Questao18 {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> mapeador = new LinkedHashMap<>();
        mapeador.put("Naum", 18);
        mapeador.put("Fulano", 19);
        mapeador.put("Ciclano", 20);
        mapeador.put("João", 65);
        mapeador.put("Maria", 34);

        mapeador.remove("Naum");

        System.out.println(mapeador);
    }
}
