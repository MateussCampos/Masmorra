package Components.entidades.blocos;

import javax.swing.ImageIcon;

public class Bloco {
    

    private boolean isAtravessavel;
    private boolean isParede;
    private boolean isCavavel;
    private boolean isVisivel;
    private boolean hasTrap;
    private ImageIcon sprite;

    

    public Bloco(boolean isAtravessavel, boolean isParede, boolean isCavavel,boolean isVisivel, boolean hasTrap, ImageIcon sprite) {
        this.isAtravessavel = isAtravessavel;
        this.isParede = isParede;
        this.isCavavel = isCavavel;
        this.sprite = sprite;
        this.hasTrap=hasTrap;
    }



    public boolean isAtravessavel() {
        return isAtravessavel;
    }



    public void setAtravessavel(boolean isAtravessavel) {
        this.isAtravessavel = isAtravessavel;
    }



    public boolean isParede() {
        return isParede;
    }



    public void setParede(boolean isParede) {
        this.isParede = isParede;
    }



    public boolean isCavavel() {
        return isCavavel;
    }



    public void setCavavel(boolean isCavavel) {
        this.isCavavel = isCavavel;
    }



    public ImageIcon getSprite() {
        return sprite;
    }



    public void setSprite(ImageIcon sprite) {
        this.sprite = sprite;
    }



    public boolean isVisivel() {
        return isVisivel;
    }



    public void setVisivel(boolean isVisivel) {
        this.isVisivel = isVisivel;
    }

    




}
