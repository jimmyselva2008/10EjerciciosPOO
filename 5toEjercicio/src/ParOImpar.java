import javax.swing.*;

public class ParOImpar {
    public static void main(String[] args) {
        // Solicitar el número entero
        String input = JOptionPane.showInputDialog("Introduce un número entero:");

        if (input != null && !input.isEmpty()) {
            try {

                long numero = Long.parseLong(input);

                //
                if (numero % 2 == 0) {
                    JOptionPane.showMessageDialog(null, "El número " + numero + " es PAR.");
                } else {
                    JOptionPane.showMessageDialog(null, "El número " + numero + " es IMPAR.");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Por favor, introduce solo números enteros.");
            }
        }
    }
}
