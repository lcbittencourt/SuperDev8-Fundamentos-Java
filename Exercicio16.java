/*Criar o método main.
    O que deve ser feito:
    - Solicitar a idade de 4 participantes.
    - Utilizar for para repetir o cadastro.
    - A idade deve ser maior que 0 e menor que 130.
    - Enquanto a idade estiver inválida, pedir novamente.
    - Utilizar try/catch para evitar erro caso o usuário digite texto.
    - Ao final, apresentar uma mensagem informando que as idades foram cadastradas.*/

    import javax.swing.JOptionPane;

    public class Exercicio16 {
        public static void main (String[] args){
            for (int indice = 1; indice <= 4; indice = indice + 1) {

            int idade = 0;
            boolean valida = false;

            while (!valida) {
                try {
                    String entrada = JOptionPane.showInputDialog(
                        "Digite a idade do participante " + indice + ":"
                    );

                    idade = Integer.parseInt(entrada);

                    if (idade > 0 && idade < 130) {
                        valida = true;
                    } else {
                        JOptionPane.showMessageDialog(null,
                            "Idade inválida. Digite um valor entre 1 e 129."
                        );
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                        "Erro: digite apenas números."
                    );
                }
            }
        }

        JOptionPane.showMessageDialog(null,
            "Idades cadastradas com sucesso!"
        );
        }
    }