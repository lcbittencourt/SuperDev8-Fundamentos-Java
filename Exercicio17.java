/*Criar o método main.
    O que deve ser feito:
    - Solicitar a quantidade de alunos que participarão de uma excursão.
    - Utilizar for para cadastrar essa quantidade.
    - Para cada aluno, solicitar:
      a) nome
      b) idade
      c) se possui autorização dos responsáveis
    - Contar quantos alunos possuem autorização.
    - Contar quantos alunos não possuem autorização.
    - Ao final, apresentar:
      a) quantidade autorizada
      b) quantidade não autorizada*/

import javax.swing.JOptionPane;

public class Exercicio17 {
    public static void main (String[] args){
        int quantidadeAlunos = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de alunos"));

        int autorizados = 0;
        int naoAutorizados = 0;

        for(int indice = 1; indice <= quantidadeAlunos; indice = indice + 1) {
            String nome = JOptionPane.showInputDialog("Nome do aluno" + indice + ":");

            int idade = Integer.parseInt(JOptionPane.showInputDialog("Idade do aluno" + indice + ":"));

            String autorizacao = JOptionPane.showInputDialog("Possui autorização dos responsáveis? (sim/não)");

            if (autorizacao.equalsIgnoreCase("sim")){
                autorizados = autorizados + 1;
            } else {
                naoAutorizados = naoAutorizados + 1;
            }
        }

        JOptionPane.showMessageDialog(null,
        "Alunos autorizados: " + autorizados +
        "\nAlunos não autorizados: " + naoAutorizados
        );
    }
}