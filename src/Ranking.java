import java.awt.CardLayout;

import javax.swing.JPanel;

public class Ranking {
    private int[] pontuacoes = new int[100];
    private int quantidade = 0;
    private boolean crescente = false;

    public void adicionar(int pontuacao) {
        if (quantidade < pontuacoes.length) {
            pontuacoes[quantidade] = pontuacao;
            quantidade++;
        }
    }

    public void ordenar(int ordem, boolean crescente) {
        this.crescente = crescente;
        int[] copia = new int[quantidade];
        for (int i = 0; i < quantidade; i++) {
            copia[i] = pontuacoes[i];
        }

        if (ordem == 1) {
            Ordenacao.insertionSort(copia);
        } else {
            Ordenacao.mergeSort(copia, 0, copia.length - 1);
        }

        if (!crescente) {
            Ordenacao.BubbleSort(copia);
        }

        for (int i = 0; i < quantidade; i++) {
            pontuacoes[i] = copia[i];
        }

    }

    public int buscaBinaria(int valor) {

        int inicio = 0;
        int fim = quantidade - 1;

        while (inicio <= fim) {

            int meio = (inicio + fim) / 2;

            if (pontuacoes[meio] == valor) {
                return meio;
            } else if (crescente ? pontuacoes[meio] < valor : pontuacoes[meio] > valor) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        return -1;
    }

    public int[] getPontuacoes() {
        return pontuacoes;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
