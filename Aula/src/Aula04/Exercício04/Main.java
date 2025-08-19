package Aula04.Exercício04;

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

        // Tranferindo vida zumbi
        if(z1.transfereVida(z2, 50)){
            // Z1 transferindo vida para o Z2 (Se for bem sucedida (retorna True)
            System.out.println("Fazendo z1 transferir 50 para z2");
            System.out.println("Vida do zumbi z1: " + z1.vida);
            System.out.println("Vida do zumbi z2: " + z2.vida);
        }

        // Tentando trasnferir 150 do Z1 para Z2
        if(z1.transfereVida(z2, 150)){
            // Caso teho vida suficientex exibe novos valores
            System.out.println("Fazendo z1 transferir 150 para z2");
            System.out.println("Vida do zumbi z1: " + z1.vida);
            System.out.println("Vida do zumbi z2: " + z2.vida);
        }else{

            // Caso contrário, a transferência não ocorre e a mensagem é exibida
            System.out.println("A vida não foi alterada!!");
        }


    }
}
