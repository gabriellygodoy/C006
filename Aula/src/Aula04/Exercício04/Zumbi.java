package Aula04.Exercício04;

public class Zumbi {
    double vida;
    String nome;
    // Metodo que retorna o valor da vida do zumbi atual
    double mostraVida(){
        return this.vida;
    }
    // Transferindo vida para outro zumbi
    boolean transfereVida(Zumbi zumbiAlvo, double quantia){
        // Verifica se o zumbi atual tem vida suficiete para  transferir
        if(this.vida > quantia){
            // Subtraindo a quantia de vida do zumbi atual
            vida -= quantia;
            // Add a mesma quantia ao zumbi alvo
            zumbiAlvo.vida += quantia;
            return true; // Transferência concluida com sucesso
        }else{
            // Caso não tenha vida suficiente, exibe uma mensagem o console
            System.out.println("Não posso transferir a quantidade: "
                    + quantia + " pois minha vida é: " + this.vida);
            return false; // Indica que a transferência falhou
        }

    }
}
