package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Guerreira extends Personagem {
    private int escudo = 3;

    public Guerreira (String nome){
        super (nome);
    }
    public boolean defender () {
        if (this.escudo > 0){
            this.escudo--;
            return true;
        }
        return false;
    }

}
