/*Criar o método main.
    O que deve ser feito:
    - Solicitar o nome completo de uma pessoa.
    - Remover espaços do começo e do fim.
    - Descobrir a posição do primeiro espaço.
    - Separar o primeiro nome.
    - Separar o restante do nome.
    - Apresentar:
      a) nome completo tratado
      b) primeiro nome
      c) restante do nome
      d) quantidade total de caracteres*/

    import javax.swing.JOptionPane;
    
    public class Exercicio11 {
        public static void main (String[] args) {
            String nome = JOptionPane.showInputDialog("Digite o nome completo");
            String nomeSemEspaco = nome.trim();

            int posicaoEspaco = nomeSemEspaco.indexOf(" ");

            String primeiroNome = nomeSemEspaco.substring(0, posicaoEspaco);
            String restoNome = nomeSemEspaco.substring(posicaoEspaco + 1);

            int quantidadeCaracteres = nomeSemEspaco.length();

        JOptionPane.showMessageDialog(null,
            "Nome completo: " + nome +
            "\nPrimeiro nome: " + primeiroNome +
            "\nRestante do nome: " + restoNome +
            "\nQuantidade de caracteres: " + quantidadeCaracteres
        );

        }
    }