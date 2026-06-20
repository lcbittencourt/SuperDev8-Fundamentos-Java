/*Criar o método main.

   O que deve ser feito:
   - Criar uma variável String para armazenar o título de um livro.
   - Criar uma variável String para armazenar o nome do autor.
   - Criar uma variável int para armazenar a quantidade de páginas.
   - Criar uma variável double para armazenar a avaliação do livro.
   - Criar uma variável boolean para informar se o livro já foi lido.
   - Criar uma variável char para armazenar a classificação do livro.
   - Apresentar todas as informações no console.*/

import javax.swing.JOptionPane;

public class Exercicio02 {

    public static void main(String[] args) {

        String titulo = JOptionPane.showInputDialog("Digite o título");
        String autor = JOptionPane.showInputDialog("Digite o autor");
        int quantidadePaginas = Integer.parseInt(JOptionPane.showInputDialog("Digite a quatidade de páginas"));
        double avaliacao = Double.parseDouble(JOptionPane.showInputDialog("Digite uma nota de 0 a 5").replace(",", "."));
        boolean livroLido = Boolean.parseBoolean(JOptionPane.showInputDialog("Foi lido? [true/false]"));
        char classificacao = JOptionPane.showInputDialog("Insira uma classificação [A/Z]").charAt(0);

        JOptionPane.showMessageDialog(null,
            "Nome do livro: " + titulo + 
            "\nAutor: " + autor +
            "\nQuantidade de páginas: " + quantidadePaginas +
            "\nNota: " + avaliacao +
            "\nFoi lido?: " + livroLido +
            "\nClassificação: " + classificacao
        );
    }
}
