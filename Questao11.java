package Atividade;

import java.util.HashMap;

public class Questao11 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Naum", 18);
        Pessoa pessoa2 = new Pessoa("João", 21);
        Pessoa pessoa3 = new Pessoa("Maria", 21);
        HashMap<String, Pessoa> mapeador = new HashMap<>();
        mapeador.put(pessoa1.nome, pessoa1);
        mapeador.put(pessoa2.nome, pessoa2);
        mapeador.put(pessoa3.nome, pessoa3);

        System.out.println(mapeador);
    }
}
