/*Criar o método main.
   O que deve ser feito:
   - Solicitar o nome de um visitante.
   - Solicitar uma opção de setor do museu:
     1 - História
     2 - Tecnologia
     3 - Arte
     4 - Ciências
   - Utilizar switch para escolher o setor.
   - Apresentar uma mensagem informando qual setor o visitante escolheu.
   - Caso a opção seja inválida, apresentar mensagem de erro.*/

   import javax.swing.JOptionPane;
   
   public class Exercicio07 {
    public static void main (String[] args){
        String nome = JOptionPane.showInputDialog("Digite o nome do visitante");
        int opcao = Integer.parseInt(JOptionPane.showInputDialog("""
        1 - História
        2 - Tecnologia
        3 - Arte
        4 - Ciências
        """));

        String setor;

        switch (opcao) {
            case 1:
                JOptionPane.showMessageDialog(null,
                    setor = "História");
                break;
            case 2:
                JOptionPane.showMessageDialog(null,
                    setor = "Tecnologia");
                break;
            case 3:
                JOptionPane.showMessageDialog(null,
                    setor = "Arte");
                break;
            case 4:
                JOptionPane.showMessageDialog(null,
                    setor = "Ciências");
                break;
            default:
                JOptionPane.showMessageDialog(null,
                    "Opção inválida");
            return;
        }

        JOptionPane.showMessageDialog(null,
            "Nome do visitante: " + nome +
            "\nSetor de: " + setor
        );
    }
   }