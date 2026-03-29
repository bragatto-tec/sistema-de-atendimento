package com.atendimento.model;

import java.util.ArrayList;

public class FilaCircular<T> {
    private static final int TAM_DEFAULT = 100;
    private int inicio, fim, qtde;
    private T e[];

    @SuppressWarnings("unchecked")
    public FilaCircular(int tamanho) {
        this.inicio = this.fim = this.qtde = 0;
        e = (T[]) new Object[tamanho];
    }

    public FilaCircular() {
        this(TAM_DEFAULT);
    }

    public boolean isEmpty() {
        return (qtde == 0);
    }

    public boolean isFull() {
        return (qtde == e.length);
    }

    public void enqueue(T e) throws Exception {
        if (!isFull()) {
            this.e[this.fim++] = e;
            this.fim = this.fim % this.e.length;
            this.qtde++;
        } else
            throw new Exception("Overflow - Estouro de Fila");
    }

    public T dequeue() throws Exception {
        T aux;
        if (!isEmpty()) {
            aux = this.e[this.inicio];
            this.inicio = ++this.inicio % this.e.length;
            this.qtde--;
            return aux;
        } else {
            throw new Exception("Underflow - Esvaziamento de Fila");
        }
    }

    public T front() throws Exception {
        if (!isEmpty())
            return e[inicio];
        else {
            throw new Exception("Underflow - Esvaziamento de Fila");
        }
    }

    public T rear() throws Exception {
        if (!isEmpty()) {
            int pfinal;
            if (this.fim != 0) pfinal = this.fim - 1;
            else pfinal = this.e.length - 1;
            return this.e[pfinal];
        } else {
            throw new Exception("Underflow - Esvaziamento de Fila");
        }
    }

    public int size() {
        return qtde;
    }

    public ArrayList<T> getAll() {
        ArrayList<T> lista = new ArrayList<>();
        if (!isEmpty()) {
            int i = inicio;
            for (int count = 0; count < qtde; count++) {
                lista.add(e[i]);
                i = ++i % e.length;
            }
        }
        return lista;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Fila Circular] inicio: ")
            .append(inicio)
            .append(", fim: ")
            .append(fim)
            .append(", capacidade: ")
            .append(e.length)
            .append(", quantidade de elementos: ")
            .append(qtde);

        sb.append("\nConteudo da Fila': [ ");

        if (!isEmpty()) {
            int i = inicio;
            for (int count = 0; count < qtde; count++) {
                if (count != qtde - 1) sb.append(e[i]).append(", ");
                else sb.append(e[i]);
                i = ++i % e.length;
            }
        } else {
            sb.append("FILA VAZIA");
        }

        sb.append(" ]");
        return sb.toString();
    }
}
