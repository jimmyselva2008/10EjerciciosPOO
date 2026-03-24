import javax.swing.*;

public class edad {
    public static void main(String[] args) {
        //Solicitar la edad
        String input = JOptionPane.showInputDialog("Introduce tu edad:");

        if (input != null && !input.isEmpty()) {
            try {
                int edad = Integer.parseInt(input);

                if (edad >= 18) {
                    JOptionPane.showMessageDialog(null, "Eres MAYOR de edad.");
                } else if (edad < 0) {
                    JOptionPane.showMessageDialog(null, "La edad no puede ser negativa.");
                } else {
                    JOptionPane.showMessageDialog(null, "Eres MENOR de edad.");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Introduce un número entero válido.");
            }
        }
    }
}
