/*Criar o método main.
    O que deve ser feito:
    - Solicitar uma mensagem de atendimento.
    - Verificar se a mensagem contém a palavra "urgente".
    - Verificar se a mensagem contém a palavra "cancelar".
    - Se possuir "urgente", apresentar "Atendimento prioritário".
    - Se possuir "cancelar", apresentar "Solicitação de cancelamento".
    - Caso não possua nenhuma das palavras, apresentar "Atendimento comum".
    - A comparação deve ignorar maiúsculas e minúsculas.*/

import javax.swing.JOptionPane;

public class Exercicio10 {
    public static void main (String[] args) {;
        String mensagem = JOptionPane.showInputDialog("Digite a mensagem para iniciar atendimento");
        String mensagemTratada = mensagem.toLowerCase();

        boolean urgente = mensagemTratada.contains("urgente") || mensagemTratada.contains("urgência");
        boolean cancelar = mensagemTratada.contains("cancelar") || mensagemTratada.contains("cancelamento");

        String situacao;

        if (urgente) {
            situacao = "Atendimento prioritário";
        } else if (cancelar) {
            situacao = "Solicitação de cancelamento";
        } else {
            situacao = "Atendimento comum";
        }
    JOptionPane.showMessageDialog(null,
    "Mensagem: " + mensagemTratada +
    "\nSituação: " + situacao
    );
    }

}