

import javax.swing.JOptionPane;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int numero[] = new int[20];

        for (int i = 0; i < 20; i++) {
            numero[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero:"));

        }
        Arrays.sort(numero);
        String resultado = "Números em ordem crescente: \n";
        for (int i = 0; i < 20; i++) {
            resultado += numero[i] + "\n";
        }
        JOptionPane.showMessageDialog(null, resultado);

    }
}
