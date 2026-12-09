package components.entidades.mobs;

public class Monstro extends Criatura {
    private final String nome;
    private final int pontosRecompensa;
    private final char simbolo;

    public Monstro(String nome, int vida, int dano, int pontosRecompensa, char simbolo, int x, int y) {
        super(null, false, vida, dano, x, y);
        this.nome = nome;
        this.pontosRecompensa = pontosRecompensa;
        this.simbolo = simbolo;
    }

    public String getNome() { return nome; }
    public int getPontosRecompensa() { return pontosRecompensa; }
    public char getSimbolo() { return simbolo; }
    public boolean estaVivo() { return getVida() > 0; }
    public void receberDano(int dano) { if (dano > 0) setVida(Math.max(0, getVida() - dano)); }

    public static Monstro criarPorSimbolo(char simbolo, int x, int y) {
        switch (simbolo) {
            case 'B': return new Monstro("Chefe da Masmorra", 150, 25, 150, 'B', x, y);
            case 'M':
            default:
                // Variação determinística para que o mapa tenha três tipos de inimigos.
                int tipo = Math.floorMod(x + y, 3);
                if (tipo == 0) return new Monstro("Goblin", 30, 8, 20, 'M', x, y);
                if (tipo == 1) return new Monstro("Esqueleto", 45, 12, 35, 'M', x, y);
                return new Monstro("Orc", 65, 16, 50, 'M', x, y);
        }
    }
}
