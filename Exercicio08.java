/*Criar o método main.
   O que deve ser feito:
   - Solicitar um nome de usuário para cadastro.
   - Remover os espaços do começo e do fim.
   - Verificar se o nome de usuário possui pelo menos 6 caracteres.
   - Verificar se o nome de usuário possui espaço no meio.
   - Apresentar:
     a) usuário original digitado
     b) usuário tratado
     c) quantidade de caracteres
     d) se o usuário é válido ou inválido*/

    import javax.swing.JOptionPane;
    
    public class Exercicio08 {
        public static void main (String[] args){
            String nome = JOptionPane.showInputDialog("Digite o nome do usuário");

            String espacoRemovido = nome.trim();

            int quantidadeCaracteres = espacoRemovido.length();

            boolean espacoMeio = espacoRemovido.contains(" ");

            boolean usuarioValido = quantidadeCaracteres <= 6 && !espacoMeio;

        JOptionPane.showMessageDialog(null,
        "Usuário original: " + nome +
        "\nUsuário tratado: " + espacoRemovido + 
        "\nQuantidade de caracteres: " + quantidadeCaracteres +
        "\nSituação: " + (usuarioValido ? "Usuário Válido" : "Usuário Inválido")
        );
        }
     }
