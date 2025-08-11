import javax.swing.JOptionPane;

public class Exercicios1 {
    public static void main(String[] args) {
        try{
            String n1 = JOptionPane.showInputDialog(null, "Qual o primeiro número", "Somatória", JOptionPane.QUESTION_MESSAGE);
            if(n1 != null){
                int num1 = Integer.parseInt(n1);
                String n2 = JOptionPane.showInputDialog(null, "Qual o segundo número", "Somatória", JOptionPane.QUESTION_MESSAGE);
                if(n2 != null){
                    int num2 = Integer.parseInt(n2);
                    JOptionPane.showMessageDialog(null, "Resultado = " + (num1 + num2), "Results", JOptionPane.DEFAULT_OPTION);
                }
            }
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog (null, "Entrada Inválida", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}