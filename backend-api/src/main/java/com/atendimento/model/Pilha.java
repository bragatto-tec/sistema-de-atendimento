package com.atendimento.model;

import java.util.ArrayList;

public class Pilha<T> {
    private static final int TAM_DEFAULT = 100;
    private int topoPilha;
    private T e[];

    @SuppressWarnings("unchecked")
    public Pilha(int tamanho) {
        this.e = (T[]) new Object[tamanho];
        this.topoPilha = -1;
    }

    public Pilha() {
        this(TAM_DEFAULT);
    }

    public boolean isEmpty() {
        return this.topoPilha == -1;
    }

    public boolean isFull() {
        return this.topoPilha == this.e.length - 1;
    }

    public void push(T e) throws Exception {
        if (!this.isFull())
            this.e[++this.topoPilha] = e;
        else
            throw new Exception("Overflow - Estouro de Pilha");
    }

    public T pop() throws Exception {
        if (!this.isEmpty())
            return this.e[this.topoPilha--];
        else {
            throw new Exception("Underflow - Esvaziamento de Pilha");
        }
    }

    public T top() throws Exception {
        if (!this.isEmpty())
            return this.e[this.topoPilha];
        else {
            throw new Exception("Underflow - Esvaziamento de Pilha");
        }
    }

    public T topo() throws Exception {
        return top();
    }

    public int sizeElements() {
        return topoPilha + 1;
    }

    public ArrayList<T> getAll() {
        ArrayList<T> lista = new ArrayList<>();
        for (int i = 0; i <= topoPilha; i++) {
            lista.add(e[i]);
        }
        return lista;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Pilha] topoPilha: ")
            .append(topoPilha)
            .append(", capacidade: ")
            .append(e.length)
            .append(", quantidade de elementos: ")
            .append(sizeElements());
        if (topoPilha != -1) {
            sb.append(", valor do Topo: ")
                .append(this.e[this.topoPilha]);
        } else sb.append(", valor do Topo: PILHA VAZIA");

        sb.append("\nConteudo da Pilha': [ ");

        for (int i = 0; i <= topoPilha; ++i)
            if (i != topoPilha) sb.append(e[i]).append(", ");
            else sb.append(e[i]);
        sb.append(" ]");
        return sb.toString();
    }
}
