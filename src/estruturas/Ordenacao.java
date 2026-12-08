

package estruturas;
import controle.Partida;
public class Ordenacao {

    public static void insertionSort(Partida[] vetor) {
        for (int i = 1; i < vetor.length; i++) {
            Partida valor = vetor[i];
            int j = i - 1;
            while (j >= 0 && vetor[j].getPontuacao() > valor.getPontuacao()) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = valor;
        }
    }

    public static void mergeSort(Partida[] vetor, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }
        int meio = inicio + (fim - inicio) / 2;
        mergeSort(vetor, inicio, meio);
        mergeSort(vetor, meio + 1, fim);
        intercalar(vetor, inicio, meio, fim);
    }

    public static void intercalar(
            Partida[] vetor, int inicio, int meio, int fim) {
        Partida[] auxiliar = new Partida[fim - inicio + 1];
        int i = inicio;
        int j = meio + 1;
        int k =0;
        while (i <= meio && j <= fim) {
            if (vetor[i].getPontuacao() <= vetor[j].getPontuacao()) {
                auxiliar[k] = vetor[i];
                i++;
            } else {
                auxiliar[k] = vetor[j];
                j++;
            }
            k++;
        }
        while (i <= meio) {
            auxiliar[k] = vetor[i];
            i++;
            k++;
        }
        while (j <= fim) {
            auxiliar[k] = vetor[j];
            j++;
            k++;
        }
        for (int p = inicio; p <= fim; p++) {
            vetor[p] = auxiliar[p - inicio];
        }
    }

    public static void bubbleSort(Partida[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            for (int j = 0; j < vetor.length - 1 - i; j++) {
                if (vetor[j].getPontuacao() < vetor[j + 1].getPontuacao()) {
                    Partida aux = vetor[j]; // era int, agora Partida
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                }
            }
        }
    }

    

}
