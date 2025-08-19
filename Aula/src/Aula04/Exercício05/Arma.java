package Aula04.Exercício05;

public class Arma { // Classe arma
    //Atributos arma
    String nome,descricao;
    int poder, resistencia;
    // Exibir arma no console
    void mostrarInfo(){
        System.out.println("Descricao: " + descricao);
        System.out.println("Resistencia: " + resistencia);
    }
}
