/*Criar o método main.
    O que deve ser feito:
    - Criar um vetor de String com 4 posições para nomes de jogos.
    - Preencher manualmente as 4 posições do vetor.
    - Alterar o nome do segundo jogo.
    - Apresentar todos os jogos em uma única mensagem.
    - Apresentar também a quantidade de jogos usando length.*/

import javax.swing.JOptionPane;

public class Exercicio19 {

    public static void main(String[] args) {

        String[] jogos = new String[4];

        for (int indice = 0; indice < jogos.length; indice = indice + 1) {
            jogos[indice] = JOptionPane.showInputDialog("Digite o nome do jogo " + (indice + 1) + ":");
        }

        jogos[1] = JOptionPane.showInputDialog("Digite o novo nome para o segundo jogo:");

        String mensagem = "Jogos cadastrados:\n";

        for (int i = 0; i < jogos.length; i++) {
            mensagem += "- " + jogos[i] + "\n";
        }

        mensagem += "\nQuantidade de jogos: " + jogos.length;

        JOptionPane.showMessageDialog(null, mensagem);
    }
}