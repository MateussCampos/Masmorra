package estruturas;

import components.entidades.mobs.Monstro;

public class NoMonstro {
    Monstro monstro;
    NoMonstro proximo;

    public NoMonstro(Monstro monstro) {
        this.monstro = monstro;
    }
}
