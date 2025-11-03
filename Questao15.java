package Atividade;

import java.util.LinkedList;
import java.util.Stack;

public class Questao15 {
    public static void main(String[] args) {
        Stack<String> pilha = new Stack<>();

        pilha.add("A");
        pilha.add("B");
        pilha.add("C");
        pilha.add("D");

        while (!pilha.isEmpty()) {
            String elemento = pilha.pop();
            System.out.println("Removido: " + elemento);
            System.out.println("Pilha atual: " + pilha);
        }
    }
}
