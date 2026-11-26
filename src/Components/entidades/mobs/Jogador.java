package components.entidades.mobs;

public class Jogador extends Criatura {

    public Jogador() {
        super(null, false, 0, 0, 0, 0);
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
