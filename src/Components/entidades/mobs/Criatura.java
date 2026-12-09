package Components.entidades.mobs;




import javax.swing.ImageIcon;

public abstract  class Criatura {

    private ImageIcon sprite;
    private boolean ativaArmadilha;
    private int vida;
    private int dano;
    private int positionX;
    private int positionY;
    

    public Criatura(ImageIcon sprite, boolean ativaArmadilha, int vida, int dano, int positionX, int positionY) {
        this.sprite = sprite;
        this.ativaArmadilha = ativaArmadilha;
        this.vida = vida;
        this.dano = dano;
        this.positionX=positionX;
        this.positionY=positionY;
    }

    

    
    public ImageIcon getSprite() {
        return sprite;
    }

    public void setSprite(ImageIcon sprite) {
        this.sprite = sprite;
    }

    public boolean isAtivaArmadilha() {
        return ativaArmadilha;
    }

    public void setAtivaArmadilha(boolean ativaArmadilha) {
        this.ativaArmadilha = ativaArmadilha;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }


    public int getPositionX() {
        return positionX;
    }


    public void setPositionX(int positionX) {
        this.positionX = positionX;
    }


    public int getPositionY() {
        return positionY;
    }


    public void setPositionY(int positionY) {
        this.positionY = positionY;
    }




}
