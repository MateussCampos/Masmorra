package controle;
public class Partida {
    private String nome;
    private int mapa;
    private boolean venceu;
    private int tesouros, monstros, tempo, vida, penalidades;
    private  int pontuacao;

    public Partida(String nome, int mapa, boolean venceu, int tesouros, int monstros, int tempo, int vida, int penalidades){
        this.nome = nome;
        this.mapa = mapa;
        this.venceu = venceu;
        this.tesouros = tesouros;
        this.monstros = monstros;
        this.tempo = tempo;
        this.vida = vida;
        this.penalidades = penalidades;
        this.pontuacao = calcularPontuacao();
    }

    private int calcularPontuacao(){
        int pontos = tesouros * 50
           + monstros * 30
           + vida * 2 + (venceu ? 200 : 0)
           - penalidades * 10 - tempo;
        return Math.max(0, pontos);
        
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMapa() {
        return mapa;
    }

    public void setMapa(int mapa) {
        this.mapa = mapa;
    }

    public boolean isVenceu() {
        return venceu;
    }

    public void setVenceu(boolean venceu) {
        this.venceu = venceu;
    }

    public int getTesouros() {
        return tesouros;
    }

    public void setTesouros(int tesouros) {
        this.tesouros = tesouros;
    }

    public int getMonstros() {
        return monstros;
    }

    public void setMonstros(int monstros) {
        this.monstros = monstros;
    }

    public int getTempo() {
        return tempo;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getPenalidades() {
        return penalidades;
    }

    public void setPenalidades(int penalidades) {
        this.penalidades = penalidades;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(int pontuacao) {
        this.pontuacao = pontuacao;
    }

    

}
