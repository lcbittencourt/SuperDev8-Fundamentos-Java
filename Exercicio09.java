/*Criar o método main.
   O que deve ser feito:
   - Solicitar um código de cupom.
   - Verificar se o cupom começa com "PROMO".
   - Verificar se o cupom contém a palavra "VIP".
   - Verificar se o cupom termina com "2026".
   - Apresentar uma mensagem dizendo se o cupom parece promocional ou não.
   - A comparação deve ignorar letras maiúsculas e minúsculas.*/

import javax.swing.JOptionPane;

public class Exercicio09 {
    public static void main (String[] args){
        String cupom = JOptionPane.showInputDialog("Digite o código do cupom");

        String cupomTratado = cupom.toUpperCase();

        boolean comecaPromo = cupomTratado.startsWith("PROMO");

        boolean contemVip = cupomTratado.contains("VIP");

        boolean termina2026 = cupomTratado.endsWith("2026");

        boolean promocional = comecaPromo && contemVip && termina2026;

        JOptionPane.showMessageDialog(null,
                "Cupom informado: " + cupom +
                "\nComeça com PROMO: " + comecaPromo +
                "\nContém VIP: " + contemVip +
                "\nTermina com 2026: " + termina2026 +
                "\n\nResultado: " + (promocional ? "O cupom parece promocional." : "O cupom não parece promocional.")
        );
    }
}