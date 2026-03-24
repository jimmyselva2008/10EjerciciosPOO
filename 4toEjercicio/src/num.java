import javax.swing.*;

public class num {
    public static void main(String[] args) {
        // Solicitar el número al usuario
        String input = JOptionPane.showInputDialog("Introduce un número:");

        if (input != null && !input.isEmpty()) {
            try {
                // Usamos double para que el usuario pueda ingresar decimales
                double numero = Double.parseDouble(input);
                // 2. Lógica de tres vías
                if (numero > 0) {
                    JOptionPane.showMessageDialog(null, "El número " + numero + " es POSITIVO");
                } else if (numero < 0) {
                    JOptionPane.showMessageDialog(null, "El número " + numero + " es NEGATIVO");
                } else {
                    // Si no es mayor a 0 ni menor a 0, solo puede ser 0
                    JOptionPane.showMessageDialog(null, "El número es CERO. 0️⃣");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Introduce un valor numérico válido.");
            }
        }
    }
}
