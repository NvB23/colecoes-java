package Atividade;

import java.util.ArrayList;
import java.util.Comparator;

public class Questao13 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Naum", 18);
        Pessoa pessoa3 = new Pessoa("Maria", 2);
        Pessoa pessoa2 = new Pessoa("João", 21);
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);

        pessoas.sort(Comparator.comparingInt(pessoa -> pessoa.idade));

        System.out.println(pessoas);
    }
}
