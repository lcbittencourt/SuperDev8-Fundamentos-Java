/*Criar o método main.
    O que deve ser feito:
    - Criar um while para registrar 5 corridas de aplicativo.
    - Para cada corrida, solicitar:
      a) nome do passageiro
      b) distância em quilômetros
      c) tempo em minutos
    - Classificar a corrida como curta, média ou longa.
    - Considerar:
      a) curta: até 5 km
      b) média: acima de 5 km e até 15 km
      c) longa: acima de 15 km
    - Contar quantas corridas longas foram registradas.
    - Ao final, apresentar a quantidade de corridas longas.*/

    import javax.swing.JOptionPane;

    public class Exercicio13 {
        public static void main (String[] args){
           
            int indice = 0;
            int corridasLongas = 0;

            while(indice < 5){
                String nome = JOptionPane.showInputDialog("Digite o nome do passageiro");
                double distancia = Double.parseDouble(JOptionPane.showInputDialog("Digite a quilometragem"));
                int tempo = Integer.parseInt(JOptionPane.showInputDialog("Digite o tempo da viagem em minutos"));

                String classificacao;

                if (distancia <= 5) {
                    classificacao = "Corrida curta";
                } else if (distancia <= 15){
                    classificacao = "Corrida média";
                } else {
                    classificacao = "Corrida longa";
                    corridasLongas = corridasLongas + 1;
                }
                
                indice = indice + 1;
            }

            JOptionPane.showMessageDialog(null,
            "Quantidade de corridas longas: " + corridasLongas
            );
        }
    }