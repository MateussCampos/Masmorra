package estruturas;

public class Recursao {

    public static int[] explorarMasmorra(char[][] mapa, int linha, int coluna) {

        boolean[][] visitado = new boolean[mapa.length][mapa[0].length];

        int[] resultado = new int[2];

        resultado[1] = explorar(
                mapa, linha, coluna, visitado, resultado);

        return resultado;
    }

    private static int explorar(
            char[][] mapa,
            int linha,
            int coluna,
            boolean[][] visitado,
            int[] resultado) {

        // Verificar limites
        if (linha < 0 || linha >= mapa.length ||
                coluna < 0 || coluna >= mapa[linha].length) {
            return 0;
        }

        // Verificar parede
        if (mapa[linha][coluna] == '#') {
            return 0;
        }

        // Verificar se já foi visitado
        if (visitado[linha][coluna]) {
            return 0;
        }

        // Marcar como visitado
        visitado[linha][coluna] = true;

        // Verificar saída
        if (mapa[linha][coluna] == 'E') {
            resultado[0] = 1;
        }

        int quantidade = 1;

        // Cima
        quantidade += explorar(
                mapa, linha - 1, coluna, visitado, resultado);

        // Baixo
        quantidade += explorar(
                mapa, linha + 1, coluna, visitado, resultado);

        // Esquerda
        quantidade += explorar(
                mapa, linha, coluna - 1, visitado, resultado);

        // Direita
        quantidade += explorar(
                mapa, linha, coluna + 1, visitado, resultado);

        return quantidade;
    }
}
