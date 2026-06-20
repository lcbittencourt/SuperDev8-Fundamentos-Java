/*Criar o método main.
   O que deve ser feito:
   - Criar uma variável String para o nome de um evento.
   - Criar uma variável int para a quantidade de ingressos disponíveis.
   - Criar uma variável int para a quantidade de ingressos vendidos.
   - Calcular quantos ingressos ainda restam.
   - Apresentar no console:
     a) nome do evento
     b) quantidade disponível inicialmente
     c) quantidade vendida
     d) quantidade restante*/

import javax.swing.JOptionPane;

     public class Exercicio03 {
        public static void main(String[] args) {
            String evento = JOptionPane.showInputDialog("Digite o nome do evento");
            int ingressos = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de ingressos disponibilizados"));
            int vendidos = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de ingressos vendidos"));

            int ingressoRestante = ingressos - vendidos;

            JOptionPane.showMessageDialog(null,
                "Evento: " + evento +
                "\nTotal de ingressos: " + ingressos +
                "\nIngressos vendidos: " + vendidos +
                "\nIngressos restantes: " + ingressoRestante
            );
        }
     }