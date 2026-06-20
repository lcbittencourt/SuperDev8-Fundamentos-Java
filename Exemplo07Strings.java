import javax.swing.JOptionPane;

public class Exemplo07Strings {
    public void executar() {
        pegarParteString();
    }

    private void exemploRemoverEspacos() {
        String texto = "    Aniversário do Professor Francisco sem mensagem   ";

        String semEspacosComecoFim = texto.trim();

        JOptionPane.showMessageDialog(
                null,
                "Texto: " + texto + "Texto sem espaços: " + semEspacosComecoFim);
    }

    private void substituir() {
        String texto = "Minha cassa eh amarela";

        // Corrigir(substituir) palavras na String
        texto = texto
                .replace("cassa", "casa")
                .replace("eh", "é");
        JOptionPane.showMessageDialog(null, "Texto corrigido: " + texto);
    }

    private void verificarComecaCom() {
        String produto = "iPad";

        if (produto.startsWith("iP") == true ||
                produto.startsWith("Mac") == true) {
            JOptionPane.showMessageDialog(null, "Produto Maçã");
        } else {
            JOptionPane.showMessageDialog(null, "Outra empresa");
        }
    }

    private void verificarTerminaCom() {
        String empresa = "Batatinha do Lorenzo S.A.";

        String tipoEmpresa = "";

        if (empresa.endsWith("LTDA") == true) {
            tipoEmpresa = "Limitada";
        } else if (empresa.endsWith("S.A.")) {
            tipoEmpresa = "Sociedade Anonima";
        } else {
            tipoEmpresa = "MEI";
        }
        JOptionPane.showMessageDialog(null, "Empresa: " + tipoEmpresa);
    }

    private void tamanho() {
        String login = "joao_silva";

        if (login.length() >= 20) {
            JOptionPane.showMessageDialog(null,
                    "Nome da empresa deve conter no máximo 20 caracteres");
        }
    }

    private void contemTexto() {
        String mensagem = "João Silva e Souza";

        boolean ehBrasileiro;

        if (mensagem.contains("Silva")) {
            ehBrasileiro = true;
        } else {
            ehBrasileiro = false;
        }
        JOptionPane.showMessageDialog(null, "Brasileiro? " + ehBrasileiro);
    }

    private void exemploComparacao() {
        String login = "abacate";

        if (login.equals("ABACATE")) {
            JOptionPane.showMessageDialog(null, "É 'ABACATE'");
        } else {
            JOptionPane.showMessageDialog(null, "Não é 'ABACATE'");
        }

        // Comparar ignorando se é maiúsculo ou minúsculo
        if (login.equalsIgnoreCase("ABACATE")) {
            JOptionPane.showMessageDialog(null,
                    "É 'ABACATE' (foi ignorado maiúsculas e minúsculas)");
        } else {
            JOptionPane.showMessageDialog(null, "Não é 'ABACATE'");
        }
    }

    private void descobrirPosicao(){
        String nome = "Paçoca";

        int indicePosicaoC = nome.indexOf("ç");

        JOptionPane.showMessageDialog(null, 
            "Nome: " + nome + "\nPosição: " + indicePosicaoC);
    }

    private void descobrirCodigoAscii(){
        char caracter = 'b';

        int codigoAscii = (int)caracter;

        JOptionPane.showMessageDialog(null, 
            "Caracter: "  + caracter + "\nCódigo ascii: " + codigoAscii);
    }

    private void pegarCaracterDaString(){
        // Pegar o segundo caracter da string
        String mensagem = "Oi";

        char segundoCaracter = mensagem.charAt(1);

        JOptionPane.showMessageDialog(null, 
            "Mensagem: "  + mensagem + "\nSegundo caracter: '" + segundoCaracter + "'");
    }

    private void dividirString(){
        String palavraComposta = "beija-flor";

        String[] partes = palavraComposta.split("-");

        String parte1 = partes[0];
        String parte2 = partes[1];

        JOptionPane.showMessageDialog(null, 
            "Palavra composta: " + palavraComposta + 
            "\nQuantidade de partes: " + partes.length + 
             "\nParte 1: " + parte1 +
             "\nParte 2: " + parte2
        );
    }

    private void pegarParteString(){
        //                        0123456789
        String palavraComposta = "guarda-chuva";

        int indiceHifen = palavraComposta.indexOf("-");
        int tamanhoString = palavraComposta.length();

        String parte2 = palavraComposta.substring(indiceHifen + 1, tamanhoString);

        JOptionPane.showMessageDialog(null, 
            "Palavra composta: " + palavraComposta + 
             "\nParte 2: '" + parte2 + "'"
        );
    }
}