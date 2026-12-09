package controle;

import components.masmorra.Piso01;
import components.masmorra.SaladoChefe;
import components.entidades.mobs.Jogador;
import components.entidades.mobs.Monstro;
import estruturas.Fila;
import estruturas.HistoricoEventos;
import estruturas.Item;
import estruturas.ListaEncadeada;
import estruturas.Movimento;
import estruturas.Pilha;
import estruturas.Recursao;

public class ControlePartida {
    private final char[][] mapa;
    private final Jogador jogador;
    private final ListaEncadeada inventario;
    private final Pilha historicoMovimentos;
    private final Fila turnosMonstros;
    private final HistoricoEventos historicoEventos;
    private final Monstro[][] monstros;
    private boolean finalizada;
    private boolean venceu;
    private String ultimaMensagem;

    public ControlePartida(int numeroMapa) {
        mapa = numeroMapa == 2 ? new SaladoChefe().converterMapa() : new Piso01().converterMapa();
        jogador = new Jogador();
        inventario = new ListaEncadeada();
        historicoMovimentos = new Pilha();
        turnosMonstros = new Fila();
        historicoEventos = new HistoricoEventos(30);
        monstros = new Monstro[mapa.length][];
        localizarJogadorEMonstros();
        registrar("A expedição começou.");
        ultimaMensagem = "Use W, A, S, D ou as setas para explorar.";
        int temp[]= Recursao.explorarMasmorra(mapa, jogador.getPositionX(),jogador.getPositionY());
        registrar(temp[0]==1?"Existe uma saida disponível":"Não existem saidas disponiveis");
        registrar("O número de posições alcançaveis neste nivel é :" + temp[1]);
    }

    private void localizarJogadorEMonstros() {
        for (int y = 0; y < mapa.length; y++) {
            monstros[y] = new Monstro[mapa[y].length];
            for (int x = 0; x < mapa[y].length; x++) {
                char simbolo = mapa[y][x];
                if (simbolo == 'P') {
                    jogador.setPositionX(x);
                    jogador.setPositionY(y);
                } else if ((simbolo == 'M' || simbolo == 'B') && monstros[y][x] == null) {
                    Monstro monstro = Monstro.criarPorSimbolo(simbolo, x, y);
                    monstros[y][x] = monstro;
                    if (simbolo == 'B') {
                        // No mapa do chefe, o desenho 2x2 representa um único inimigo grande.
                        for (int dy = 0; dy < 2 && y + dy < mapa.length; dy++) {
                            for (int dx = 0; dx < 2 && x + dx < mapa[y + dy].length; dx++) {
                                if (mapa[y + dy][x + dx] == 'B')
                                    monstros[y + dy][x + dx] = monstro;
                            }
                        }
                    }
                    turnosMonstros.enqueue(monstro);
                }
            }
        }
    }

    public boolean mover(char direcao) {
        if (finalizada || !jogador.estaVivo())
            return false;
        int novoX = jogador.getPositionX();
        int novoY = jogador.getPositionY();
        switch (Character.toUpperCase(direcao)) {
            case 'W':
            case '8':
                novoY--;
                break;
            case 'S':
            case '2':
                novoY++;
                break;
            case 'A':
            case '4':
                novoX--;
                break;
            case 'D':
            case '6':
                novoX++;
                break;
            default:
                return false;
        }
        if (!jogador.dentroDoMapa(mapa, novoX, novoY)) {
            ultimaMensagem = "Você não pode sair dos limites da masmorra.";
            return false;
        }
        char destino = mapa[novoY][novoX];
        if (destino == '#') {
            ultimaMensagem = "Há uma parede nesse caminho.";
            return false;
        }

        if (destino == 'M' || destino == 'B') {
            Monstro monstro = monstros[novoY][novoX];
            atacar(monstro);
            if (!monstro.estaVivo()) {
                historicoMovimentos.push(new Movimento(jogador.getPositionX(), jogador.getPositionY()));
                mapa[novoY][novoX] = 'P';
                mapa[jogador.getPositionY()][jogador.getPositionX()] = '.';
                jogador.setPositionX(novoX);
                jogador.setPositionY(novoY);
            }
            processarTurnoMonstro(monstro);
            verificarDerrota();

            return true;
        }

        historicoMovimentos.push(new Movimento(jogador.getPositionX(), jogador.getPositionY()));
        mapa[jogador.getPositionY()][jogador.getPositionX()] = '.';
        mapa[novoY][novoX] = 'P';
        jogador.setPositionX(novoX);
        jogador.setPositionY(novoY);

        if (destino == 'T')
            encontrarTesouro();
        else if (destino == 'C')
            ativarArmadilha();
        else if (destino == 'E') {
            venceu = true;
            finalizada = true;
            jogador.adicionarPontos(jogador.getVida() + 100);
            registrar("O jogador alcançou a saída e concluiu a expedição!");
            ultimaMensagem = "Vitória! Você escapou da masmorra.";

            // next
        } else
            ultimaMensagem = "Você avançou pela masmorra.";

        if (!finalizada)
            processarTurnoMonstro(null);
        verificarDerrota();
        return true;
    }

    private void atacar(Monstro monstro) {
        if (monstro == null || !monstro.estaVivo())
            return;
        monstro.receberDano(jogador.getDano());
        registrar("Você atacou " + monstro.getNome() + " e causou " + jogador.getDano() + " de dano. Vida do monstro: "
                + monstro.getVida() + ".");
        if (!monstro.estaVivo()) {
            jogador.adicionarPontos(monstro.getPontosRecompensa());
            jogador.adicionarMonstroDerrotado();
            removerMonstroDoMapa(monstro);
            turnosMonstros.remover(monstro);
            registrar(monstro.getNome() + " foi derrotado. Você ganhou " + monstro.getPontosRecompensa() + " pontos.");
            ultimaMensagem = monstro.getNome() + " derrotado!";
        } else
            ultimaMensagem = "Combate: " + monstro.getNome() + " ainda tem " + monstro.getVida() + " de vida.";
    }

    private void removerMonstroDoMapa(Monstro monstro) {
        for (int y = 0; y < monstros.length; y++) {
            for (int x = 0; x < monstros[y].length; x++) {
                if (monstros[y][x] == monstro) {
                    monstros[y][x] = null;
                    if (mapa[y][x] == 'M' || mapa[y][x] == 'B')
                        mapa[y][x] = '.';
                }
            }
        }
    }

    private void processarTurnoMonstro(Monstro alvoDoJogador) {
        if (turnosMonstros.isEmpty() || finalizada)
            return;

        // A fila é circular: cada monstro vivo tem sua vez, sem perder a ordem.
        int tentativas = turnosMonstros.size();
        while (tentativas-- > 0 && jogador.estaVivo()) {
            Monstro monstro = turnosMonstros.dequeue();
            if (monstro == null || !monstro.estaVivo())
                continue;

            turnosMonstros.enqueue(monstro);
            int distancia = Math.abs(monstro.getPositionX() - jogador.getPositionX())
                    + Math.abs(monstro.getPositionY() - jogador.getPositionY());

            // Monstros em casas adjacentes podem atacar neste turno.
            if (distancia == 1) {
                jogador.receberDano(monstro.getDano());
                registrar(monstro.getNome() + " atacou você e causou " + monstro.getDano()
                        + " de dano. Vida: " + jogador.getVida() + ".");
                ultimaMensagem = monstro.getNome() + " atacou! Você perdeu "
                        + monstro.getDano() + " de vida.";
            }
        }
        verificarDerrota();
    }

    /**
     * Ataca o primeiro monstro vivo que esteja em uma das quatro casas vizinhas.
     * O ataque consome o turno do jogador, permitindo a resposta dos monstros.
     */
    public boolean atacarMonstroAdjacente() {
        if (finalizada || !jogador.estaVivo())
            return false;

        int x = jogador.getPositionX();
        int y = jogador.getPositionY();
        int[][] direcoes = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

        for (int[] direcao : direcoes) {
            int nx = x + direcao[0];
            int ny = y + direcao[1];
            if (!jogador.dentroDoMapa(mapa, nx, ny))
                continue;

            Monstro monstro = monstros[ny][nx];
            if (monstro != null && monstro.estaVivo()) {
                atacar(monstro);
                processarTurnoMonstro(monstro);
                verificarDerrota();
                return true;
            }
        }

        ultimaMensagem = "Não há monstros vivos em casas adjacentes.";
        return false;
    }

    private void encontrarTesouro() {
        int tipo = Math.floorMod(jogador.getPontos() + jogador.getMonstrosDerrotados(), 3);
        Item item;
        if (tipo == 0)
            item = new Item("Poção de vida", "Cura", 15, 1, 25);
        else if (tipo == 1)
            item = new Item("Espada antiga", "Ataque", 30, 1, 5);
        else
            item = new Item("Cristal", "Tesouro", 40, 1, 0);
        inventario.adicionar(item);
        jogador.adicionarPontos(item.getValor());
        registrar("Você encontrou: " + item.getNome() + ".");
        ultimaMensagem = "Tesouro encontrado: " + item.getNome() + "!";
    }

    private void ativarArmadilha() {
        jogador.receberDano(20);
        registrar("Você acionou uma armadilha e perdeu 20 pontos de vida.");
        ultimaMensagem = "Armadilha! Você perdeu 20 de vida.";
    }

    public boolean usarPocao() {
        if (finalizada)
            return false;
        Item pocao = inventario.consultar("Poção de vida");
        if (pocao == null || pocao.getQuantidade() <= 0) {
            ultimaMensagem = "Você não possui poção de vida.";
            return false;
        }
        if (jogador.getVida() >= jogador.getVidaMaxima()) {
            ultimaMensagem = "Sua vida já está cheia. Guarde a poção para depois.";
            return false;
        }
        jogador.recuperarVida(pocao.getEfeito());
        pocao.setQuantidade(pocao.getQuantidade() - 1);
        if (pocao.getQuantidade() == 0)
            inventario.remover(pocao.getNome());
        registrar("Você utilizou uma poção e recuperou até " + pocao.getEfeito() + " pontos de vida.");
        ultimaMensagem = "Poção utilizada.";
        processarTurnoMonstro(null);
        verificarDerrota();
        return true;
    }

    public boolean usarEspada() {
        if (finalizada)
            return false;
        Item espada = inventario.consultar("Espada antiga");
        if (espada == null || espada.getQuantidade() <= 0) {
            ultimaMensagem = "Você não possui uma espada antiga.";
            return false;
        }
        jogador.setDano(jogador.getDano() + espada.getEfeito());
        espada.setQuantidade(espada.getQuantidade() - 1);
        if (espada.getQuantidade() == 0)
            inventario.remover(espada.getNome());
        registrar("Você equipou a Espada antiga. Seu dano aumentou.");
        ultimaMensagem = "Espada equipada! Seu dano agora é " + jogador.getDano() + ".";
        return true;
    }

    public boolean desfazerMovimento() {
        if (finalizada || historicoMovimentos.isEmpty()) {
            ultimaMensagem = "Não há movimento para desfazer.";
            return false;
        }
        Movimento anterior = historicoMovimentos.pop();
        mapa[jogador.getPositionY()][jogador.getPositionX()] = '.';
        jogador.setPositionX(anterior.getX());
        jogador.setPositionY(anterior.getY());
        mapa[anterior.getY()][anterior.getX()] = 'P';
        registrar("O jogador desfez um movimento.");
        ultimaMensagem = "Você voltou para a posição anterior. Eventos e itens já ocorridos não são revertidos.";
        return true;
    }

    private void verificarDerrota() {
        if (!jogador.estaVivo() && !finalizada) {
            finalizada = true;
            venceu = false;
            registrar("Você perdeu todos os pontos de vida. Fim de jogo.");
            ultimaMensagem = "Derrota! Seus pontos de vida acabaram.";
        }
    }

    private void registrar(String evento) {
        historicoEventos.registrar(evento);
    }

    public char[][] getMapa() {
        return mapa;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public ListaEncadeada getInventario() {
        return inventario;
    }

    public HistoricoEventos getHistoricoEventos() {
        return historicoEventos;
    }

    public boolean isFinalizada() {
        return finalizada;
    }

    public boolean isVenceu() {
        return venceu;
    }

    public String getUltimaMensagem() {
        return ultimaMensagem;
    }

    public String getResumo() {
        return "Vida: " + jogador.getVida() + "/" + jogador.getVidaMaxima() +
                " | Pontos: " + jogador.getPontos() +
                " | Monstros derrotados: " + jogador.getMonstrosDerrotados() +
                " | Inventário: " + inventario.exibirInventario();
    }
}
