
package estruturas;
import controle.Partida;
public class AlgoritmosBusca {
    

    public static  int buscaSequencial(Partida[] vetor, int quantidade, String nome ){
        for(int i = 0; i < quantidade;i++){
            if(vetor[i].getNome().equalsIgnoreCase(nome)){
                return i;
            }
        }
        return -1;
    }

    public static int buscaBinaria(Partida[]vetor, int quantidade, int pontuacao, boolean crescente) {

        int inicio = 0;
        int fim = quantidade - 1;

        while (inicio <= fim) {

            int meio = (inicio + fim) / 2;

            int atual = vetor[meio].getPontuacao();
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
}
