package Aula04.Exercício03;

public class Main {
    public static void main(String[] args){
       // Criando objeto zumbi
        Zumbi z1 = new Zumbi();
        Zumbi z2 = new Zumbi();

        // Atribuindo os valores de vida para Zumbi
        z1.vida = 100;
        z2.vida = 200;

        // Exibir no console a vida atual dos Zumbis
        System.out.println("Vida do zumbi z1: " + z1.vida);
        System.out.println("Vida do zumbi z2: " + z2.vida);

        // Faz com que Z1 e Z2 apontem para o mesmo objeto memória
        z1 = z2;

        // Mostra a mensagem indicando a referência
        System.out.println("Fazendo z1 = z2");

        // Z1 e Z2 refere ao mesmo objeto (Z2) mostranndo o mesmo valor
        System.out.println("Vida do zumbi z1: " + z1.vida);
        System.out.println("Vida do zumbi z2: " + z2.vida);
    }

}
