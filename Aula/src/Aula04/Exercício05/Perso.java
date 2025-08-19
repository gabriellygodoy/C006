package Aula04.Exercício05;

public class Perso {
    String nome;
    int vida;
    Arma arma; // Cada personagem pode ter uma arma
    //Usar arma reduzz resistencia em 2
    void usarArma(){
        arma.resistencia -= 2;
    }

    //Tomar dano reduz vida em: 5
    void tomaDano(){
        vida -= 5;
    }

}
