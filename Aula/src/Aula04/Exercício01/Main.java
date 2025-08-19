package Aula04.Exercício01;

public class Main {
    public static void main(String[] args) {
        Zumbi zumbi = new Zumbi(); // criando instancias
        Zumbi zumbi2 = new Zumbi(); // criando instancias

        zumbi.nome = "Cris"; // NOME DO ZUMBI 1
        zumbi.vida = 100; // idade zumbi 1

        zumbi2.nome = "Crina"; // NOME DO ZUMBI 2
        zumbi2.vida = 200; // idade zumbi2

        zumbi.seAlimentar();
        zumbi2.seAlimentar();

    }



}

