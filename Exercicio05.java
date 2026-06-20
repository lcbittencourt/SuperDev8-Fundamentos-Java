/*Criar o método main.
   O que deve ser feito:
   - Solicitar o nome de uma criança.
   - Solicitar a idade da criança.
   - Converter a idade para int.
   - Verificar se a criança pode entrar em um brinquedo.
   - A criança só pode entrar se tiver 10 anos ou mais.
   - Apresentar uma mensagem informando:
     a) nome da criança
     b) idade
     c) se pode ou não entrar no brinquedo*/

    import javax.swing.JOptionPane;

    public class Exercicio05 {
        public static void main(String[] args) {
            String nome = JOptionPane.showInputDialog("Digite o nome da criança");
            int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade da criança"));

            String autorizacao;

            if (idade >= 10) {
                autorizacao = "Pode entrar no brinquedo.";
            }else{
                autorizacao = "Não pode entrar no brinquedo.";
            }

            JOptionPane.showMessageDialog(null,
                "Nome da criança: " + nome +
                "\nIdade da criança: " + idade +
                "\n" + autorizacao
            );
        }
    }