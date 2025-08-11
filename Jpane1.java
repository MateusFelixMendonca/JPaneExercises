
import javax.swing.JOptionPane;


public class Jpane1 {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog(null, "Nome:", "Agenda", JOptionPane.QUESTION_MESSAGE);

        JOptionPane.showMessageDialog(null, "Atenção! \n FAZER BACKUP", "ESTOK", JOptionPane.WARNING_MESSAGE);

        JOptionPane.showMessageDialog(null, "ERRO de leitura \n de Disco", "Locadora", JOptionPane.ERROR_MESSAGE);

        int resposta = JOptionPane.showConfirmDialog(null, "Excluir contato", "Agenda", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if(resposta == JOptionPane.YES_OPTION){
            JOptionPane.showMessageDialog(null, "Contato excluído", "Agenda", JOptionPane.INFORMATION_MESSAGE);
        }

        JOptionPane.showMessageDialog(null, "5 + 2 = 7 \n 5 - 2 = 3 \n 5 * 2 = 10 \n 5 / 2 = 2", "Calculadora", JOptionPane.INFORMATION_MESSAGE);

    }
}
