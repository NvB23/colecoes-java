package Atividade;

import java.util.HashMap;
import java.util.Scanner;

public class Questao9 {
    public static void main(String[] args) {
        HashMap<String, Integer> mapeador = new HashMap<>();
        mapeador.put("Naum", 18);
        mapeador.put("Fulano", 19);
        mapeador.put("Ciclano", 20);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite nome de alguém para localizar a idade: ");
        String nome = scanner.nextLine();

        Integer idade = mapeador.get(nome);

        System.out.printf("A idade do %s é %d", nome, idade);
    }
}
