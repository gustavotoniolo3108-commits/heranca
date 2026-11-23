package main;

import main.model.personagem.concreto.Guerreira;

public class Main {
    public static void main(String[] args){
        Guerreira g = new Guerreira("Katniss");
        g.receberDano(20);
        if (g.defender()){
            System.out.println("defendendo...");
        } else {
            System.out.println("desprotegido...");
        }
        System.out.println(g.getNome() + "tem " + g.getVida() + " pontos de vida.");
    }
}
