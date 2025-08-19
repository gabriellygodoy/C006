package Aula04.Exercício03;

public class Zumbi {

    // Atributos (caracteristicas objeto)
    double vida; // QTD vida Zumbi
    String nome; // Nome Zumbi

    // Metodo que retorna vida atual dele
    double mostraVida(){
        return this.vida; // This - refere objeto atual
    }

    // Transfere vida deste ZUmbi para outro
    void transfereVida(Zumbi zumbiAlvo, double quantia){
        // Reduz vida zumbi atual
        vida -= quantia;
        // Aumenta vida ZUmbi
        zumbiAlvo.vida += quantia;
    }
}
