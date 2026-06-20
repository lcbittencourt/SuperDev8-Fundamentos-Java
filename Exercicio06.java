/*Criar o método main.
   O que deve ser feito:
   - Solicitar o nome de um morador.
   - Solicitar a quantidade de energia consumida em kWh.
   - Converter o consumo para double.
   - Se o consumo for até 100 kWh, classificar como "baixo consumo".
   - Se o consumo for acima de 100 e até 300 kWh, classificar como "consumo médio".
   - Se o consumo for acima de 300 kWh, classificar como "alto consumo".
   - Apresentar:
     a) nome do morador
     b) consumo informado
     c) classificação do consumo*/

import javax.swing.JOptionPane;

     public class Exercicio06 {
        public static void main(String[] args){
            String nome = JOptionPane.showInputDialog("Digite o nome do morador");
            double consumo = Double.parseDouble(JOptionPane.showInputDialog("Digite o consumo em kWh"));

            String classificacao;

            if (consumo <= 100) {
                classificacao = "BAIXO CONSUMO";
            } else if (consumo <= 300) {
                classificacao = "CONSUMO MÉDIO";
            } else {
                classificacao = "ALTO CONSUMO";
            }

            JOptionPane.showMessageDialog(null,
                "Nome do morador: " + nome +
                "\nConsumo: " + consumo + "kWh" +
                "\n" + classificacao
            );
        }
     }