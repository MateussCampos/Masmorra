package Components.entidades.mobs;

public class Jogador extends Criatura {
    private int vidaMaxima = 100;
    private int pontos;
    private int monstrosDerrotados;

    public \Jogador() {
        super(null, false, 100, 50, 0, 0);
    }

    public void receberDano(int dano) {
        if (dano > 0)
            setVida(Math.max(0, getVida() - dano));
    }

    public void recuperarVida(int quantidade) {
        if (quantidade > 0)
            setVida(Math.min(vidaMaxima, getVida() + quantidade));
    }

    public boolean estaVivo() {
        return getVida() > 0;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getPontos() {
        return pontos;
    }

    public void adicionarPontos(int quantidade) {
        if (quantidade > 0)
            pontos += quantidade;
    }

    public int getMonstrosDerrotados() {
        return monstrosDerrotados;
    }

    public void adicionarMonstroDerrotado() {
        monstrosDerrotados++;
    }

    public boolean dentroDoMapa(char[][] mapa, int x, int y) {
        return mapa != null && y >= 0 && y < mapa.length && x >= 0 && x < mapa[y].length;
    }

    public boolean andarW(char[][] mapa, int x, int y) {

        // Verifica se existe espaço acima
        if (mapa[y - 1][x] == '.') {

            // Libera a posição atual
            mapa[y][x] = '.';

            // Move o jogador
            mapa[y - 1][x] = 'P';

            return true;
        }
        return false;
    }

    public boolean andarS(char[][] mapa, int x, int y) {

        // Verifica se o espaço abaixo está livre
        if (mapa[y + 1][x] == '.') {

            // Libera a posição atual
            mapa[y][x] = '.';

            // Move o jogador para baixo
            mapa[y + 1][x] = 'P';
            return true;
        }
        return false;
    }

    public boolean andarA(char[][] mapa, int x, int y) {
        // Verifica se o espaço à esquerda está livre
        if (mapa[y][x - 1] == '.') {

            // Libera a posição atual
            mapa[y][x] = '.';

            // Move o jogador para a esquerda
            mapa[y][x - 1] = 'P';
            return true;
        }
        return false;
    }

    public boolean andarD(char[][] mapa, int x, int y) {
        // Verifica se o espaço à direita está livre
        if (mapa[y][x + 1] == '.') {

            // Libera a posição atual
            mapa[y][x] = '.';

            // Move o jogador para a direita
            mapa[y][x + 1] = 'P';
            return true;
        }
        return false;
    }

    

}
