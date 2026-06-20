/*Criar o método main.
    O que deve ser feito:
    - Solicitar alturas de pessoas usando while.
    - Continuar solicitando enquanto o usuário responder "sim".
    - Após cada altura, perguntar se deseja continuar.
    - Somar todas as alturas digitadas.
    - Contar quantas alturas foram informadas.
    - Ao final, apresentar:
      a) quantidade de alturas informadas
      b) soma das alturas
      c) média das alturas*/

import javax.swing.JOptionPane;

public class Exercicio12ja {
    public static void main (String[] args){
        String opcao = "sim";
        double soma = 0;
        int quantidade = 0;

        while(!opcao.equals("não")){
            double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura"));

            soma = soma + altura;

            quantidade = quantidade + 1;

            opcao = JOptionPane.showInputDialog("Deseja continuar? sim/não");
        }

        double media = soma / quantidade;

        JOptionPane.showMessageDialog(null,
            "Quantidade de alturas informadas: " + quantidade +
            "\nSoma das alturas: " + soma +
            "\nMédia das alturas: " + media
        );
    }
}