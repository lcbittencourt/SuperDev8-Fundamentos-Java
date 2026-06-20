/*Criar o método main.
    O que deve ser feito:
    - Criar um menu com while.
    - O menu deve ter as opções:
      1 - Registrar visitante
      2 - Mostrar total de visitantes
      3 - Mostrar total de visitantes menores de idade
      4 - Sair
    - Enquanto o usuário não escolher a opção 4, o menu deve continuar aparecendo.
    - Quando escolher 1:
      - solicitar o nome do visitante
      - solicitar a idade do visitante
      - contar mais um visitante
      - se for menor de idade, contar também como menor de idade
    - Quando escolher 2, mostrar o total de visitantes.
    - Quando escolher 3, mostrar o total de visitantes menores de idade.
    - Quando escolher 4, encerrar o sistema.
    - Para opção inválida, mostrar mensagem de erro.*/

import javax.swing.JOptionPane;

public class Exercicio14 {
    public static void main (String[] args){
        int opcao = 0;

        int totalVisitantes = 0;

        int menoresIdade = 0;

        while (opcao != 4) {

            opcao = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Menu" +
                            "\n1 - Registrar visitante" +
                            "\n2 - Mostrar total de visitantes" +
                            "\n3 - Mostrar total de visitantes menores de idade" +
                            "\n4 - Sair"
                    )
            );

            switch (opcao) {
                case 1:
                    String nome = JOptionPane.showInputDialog(
                            "Digite o nome do visitante:"
                    );

                    int idade = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Digite a idade do visitante:"
                            )
                    );

                    totalVisitantes = totalVisitantes + 1;

                    if (idade < 18) {
                        menoresIdade = menoresIdade + 1;
                    }

                    JOptionPane.showMessageDialog(null,
                            "Visitante " + nome + " registrado."
                    );
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null,
                            "Total de visitantes: " + totalVisitantes
                    );
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null,
                            "Total de menores de idade: " + menoresIdade
                    );
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,
                            "Sistema encerrado."
                    );
                    break;
                default:

                    JOptionPane.showMessageDialog(null,
                            "Opção inválida."
                    );
            }
        }
    }
}