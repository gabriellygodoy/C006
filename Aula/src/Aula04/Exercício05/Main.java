package Aula04.Exercício05;

public class Main {

    public static void main(String args[]){// Criando objetos
        Perso perso1 = new Perso();
        Perso perso2 = new Perso();
        // Definindo a vida inicial
        perso1.vida = 100;
        perso2.vida = 100;
        //Objeto arma
        Arma arma1 = new Arma();
        Arma arma2 = new Arma();
        //Descrição da arma
        arma1.descricao = "katana";
        arma2.descricao = "Adaga";
        // resistência inicial
        arma1.resistencia = 100;
        arma2.resistencia = 100;
        // Atribuindo armas aos personagens
        perso1.arma = arma1;
        perso2.arma = arma2;
        // Vida atual do perso1
        System.out.println("Vida do perso1: " + perso1.vida);
        // Perso1 tomou danno (Vida é reduzida)
        perso1.tomaDano();
        // Vida perso1 após dano
        System.out.println("Vida do perso1 apos tomar dano: " + perso1.vida);
        // info arma perso2
        System.out.println("Info da Arma do perso2");
        perso2.arma.mostrarInfo();
        // Usando arma perso2 (reduziu resistência)
        perso2.usarArma();
        System.out.println("Usou a Arma");
        // Exibindo info após uso
        System.out.println("Nova Info");
        perso2.arma.mostrarInfo();
    }
}
