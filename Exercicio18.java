/*Criar o método main.
    O que deve ser feito:
    - Utilizar for para solicitar 6 distâncias percorridas em caminhadas.
    - Somar todas as distâncias.
    - Descobrir a maior distância.
    - Descobrir a menor distância.
    - Calcular a média das distâncias.
    - Ao final, apresentar:
      a) soma das distâncias
      b) maior distância
      c) menor distância
      d) média das distâncias*/

import javax.swing.JOptionPane;

public class Exercicio18 {
    public static void main (String[] args) {
        double soma = 0;
        double maior = 0;
        double menor = 0;

        for (int indice = 1; indice <= 6; indice = indice + 1){
            double distancia = Double.parseDouble(JOptionPane.showInputDialog("Digite a distância percorrida em metros" + indice + ":"));

            soma = soma + distancia;

            if (indice == 1) {
                maior = distancia;
                menor = distancia;
            }
            if (distancia > maior) {
                maior = distancia;
            }
            if (distancia < menor) {
                menor = distancia;
            }
        }

        double media = soma / 6;

        JOptionPane.showMessageDialog(null,
        "Soma das distâncias: " + soma + " metros" +
        "\nMaior distância: " + maior + " metros" +
        "\nMenor distância: " + menor + " metros" +
        "\nMédia das distâncias: " + media + " metros"
        );

    }
}