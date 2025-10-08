import javax.swing.JOptionPane;

public class Questão5 {

    public static void main(String[] args) {

        try {
            double num1 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o primeiro número:")
            );

            double num2 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o segundo número:")
            );

            
            String[] opcoes = {"+", "-", "×", "÷"};
            int escolha = JOptionPane.showOptionDialog(
                    null,
                    "Escolha a operação:",
                    "Operação",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            double resultado = 0;
            boolean operacaoValida = true;

        
            switch (escolha) {
                case 0:
                    resultado = num1 + num2;
                    break;
                case 1:
                    resultado = num1 - num2;
                    break;
                case 2: 
                    resultado = num1 * num2;
                    break;
                case 3: 
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(null, "Erro: divisão por zero!");
                        operacaoValida = false;
                    } else {
                        resultado = num1 / num2;
                    }
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Nenhuma operação selecionada.");
                    operacaoValida = false;
            }

        
            if (operacaoValida) {
                JOptionPane.showMessageDialog(
                        null,
                        "Resultado: " + resultado,
                        "Resultado",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: valor digitado inválido!");
        }
    }
}
