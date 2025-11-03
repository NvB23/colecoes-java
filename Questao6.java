package Atividade;

import java.util.Arrays;
import java.util.HashSet;

public class Questao6 {
    public static void main(String[] args) {
        HashSet<String> cidades = new HashSet<>(Arrays.asList("Sousa", "Cajazeiras", "Patos", "Campina Grande", "João Pessoa"));
        for (String cidade : cidades) {
            System.out.println(cidade);
        }
    }
}
