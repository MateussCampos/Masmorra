import java.awt.CardLayout;

import javax.swing.JPanel;

public class Ranking {
    private Partida[] partidas = new Partida[100];
    private int quantidade = 0;
    private boolean crescente = false;

    public void adicionar(Partida partida) {
        if (quantidade < partidas.length) {
            partidas[quantidade] = partida;
            quantidade++;
        }
    }

    public void ordenar(int ordem, boolean crescente) {
        this.crescente = crescente;
        Partida[] copia = new Partida[quantidade];
        for (int i = 0; i < quantidade; i++) {
            copia[i] = partidas[i];
        }

        if (ordem == 1) {
            Ordenacao.insertionSort(copia);
        } else {
            Ordenacao.mergeSort(copia, 0, copia.length - 1);
        }

        if (!crescente) {
            Ordenacao.bubbleSort(copia);
        }

        for (int i = 0; i < quantidade; i++) {
            partidas[i] = copia[i];
        }

    }

    public int buscaBinaria(int pontuacao) {

        int inicio = 0;
        int fim = quantidade - 1;

        while (inicio <= fim) {

            int meio = (inicio + fim) / 2;

            int atual = partidas[meio].getPontuacao();
            if(atual == pontuacao){
                return meio;
            }
            if(crescente ? atual < pontuacao : atual > pontuacao){
                inicio = meio+1;
            }else{
                fim = meio - 1;
            }
        }

        return -1;
    }

    public Partida[] getPartidas(){
        return partidas;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
