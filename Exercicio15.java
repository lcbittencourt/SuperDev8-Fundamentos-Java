/*Criar o método main.
    O que deve ser feito:
    - Solicitar a quantidade de minutos utilizados em uma ligação.
    - Utilizar try/catch para tratar erro de conversão.
    - Se o número for válido, calcular o valor da ligação considerando R$ 0,75 por minuto.
    - Se o valor digitado for inválido, apresentar "Quantidade de minutos inválida".
    - Ao final, apresentar "Processamento finalizado".*/

import javax.swing.JOptionPane;

public class Exercicio15 {
    public static void main(String[] args) {
        try {
            String entrada = JOptionPane.showInputDialog(
                "Digite a quantidade de minutos da ligação:"
            );
            int minutos = Integer.parseInt(entrada);
            double valor = minutos * 0.75;

            JOptionPane.showMessageDialog(null,
                 "Minutos utilizados: " + minutos +
                "\nValor da ligação: R$ " + valor
            );
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Quantidade de minutos inválida"
            );
        }

        JOptionPane.showMessageDialog(null,
            "Processamento finalizado"
        );
    }
}