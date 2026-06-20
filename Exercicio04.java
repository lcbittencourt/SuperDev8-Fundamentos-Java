/*Criar o método main.
   O que deve ser feito:
   - Solicitar com JOptionPane o nome de um aluno.
   - Solicitar com JOptionPane o nome de um livro emprestado.
   - Solicitar com JOptionPane a quantidade de dias que o livro ficará emprestado.
   - Converter a quantidade de dias para int.
   - Calcular a data aproximada de devolução considerando apenas a quantidade de dias informada.
   - Apresentar em uma mensagem:
     a) nome do aluno
     b) nome do livro
     c) quantidade de dias de empréstimo
     d) mensagem informando que o empréstimo foi registrado*/

import javax.swing.JOptionPane;
import java.time.LocalDate;

public class Exercicio04 {
    public static void main(String[] args) {
        String aluno = JOptionPane.showInputDialog("Digite o nome do aluno");
        String livro = JOptionPane.showInputDialog("Digite o título do livro");
        int dias = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidades de dias"));

        LocalDate dataDevolucao = LocalDate.now().plusDays(dias);

        JOptionPane.showMessageDialog(null,
            "Nome do aluno: " + aluno +
            "\nTítulo do livro: " + livro +
            "\nPrazo do empréstimo: " + dias +
            "\nData da devolução: " + dataDevolucao +
            "\n\n Empréstimo registrado com sucesso"
        ) ;
    }
}