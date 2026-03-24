import javax.swing.*;

public class NumMayorMenor {
    public static void main(String[] args) {
        try {
            // Solicitar los dos números
            String n1 = JOptionPane.showInputDialog("Introduce el primer número:");
            String n2 = JOptionPane.showInputDialog("Introduce el segundo número:");

            if (n1 != null && n2 != null) {
                double num1 = Double.parseDouble(n1);
                double num2 = Double.parseDouble(n2);

                if (num1 > num2) {
                    JOptionPane.showMessageDialog(null, "El primer número (" + num1 + ") es MAYOR.");
                } else if (num2 > num1) {
                    JOptionPane.showMessageDialog(null, "El segundo número (" + num2 + ") es MAYOR.");
                } else {
                    // Si no es mayor ni menor, son idénticos
                    JOptionPane.showMessageDialog(null, "Ambos números son IGUALES.");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingresa valores numéricos válidos.");
        }
    }
}
