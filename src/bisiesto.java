import javax.swing.*;

public class bisiesto {
    public static void main(String[] args) {
        // Solicitar año
        String input = JOptionPane.showInputDialog("Introduce un año:");

        if (input != null && !input.isEmpty()) {
            try {
                int anio = Integer.parseInt(input);
                boolean esBisiesto = false;


                if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                    esBisiesto = true;
                }

                // Mostrar el resultado
                if (esBisiesto) {
                    JOptionPane.showMessageDialog(null, anio + " es un año bisiesto.");
                } else {
                    JOptionPane.showMessageDialog(null, anio + " NO es un año bisiesto.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, introduce un número válido.");
            }
        }
    }
}
