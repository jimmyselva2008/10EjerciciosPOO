import javax.swing.*;

public class descuento {
    public static void main(String[] args) {
        // Solicitar el monto de la compra
        String input = JOptionPane.showInputDialog("Introduce el total de la compra (C$):");

        if (input != null && !input.isEmpty()) {
            try {
                double totalOriginal = Double.parseDouble(input);
                double descuento = 0;
                double totalFinal;

                if (totalOriginal > 1000) {
                    // Calculamos el 10% (0.10)
                    descuento = totalOriginal * 0.10;
                    totalFinal = totalOriginal - descuento;

                    JOptionPane.showMessageDialog(null,
                            "¡Felicidades! Aplica un descuento del 10%.\n" +
                                    "Monto original: C$ " + totalOriginal + "\n" +
                                    "Descuento aplicado: C$ " + descuento + "\n" +
                                    "Total a pagar: C$ " + totalFinal);
                } else {
                    totalFinal = totalOriginal;
                    JOptionPane.showMessageDialog(null,
                            "Compra menor a C$ 1000. No aplica descuento.\n" +
                                    "Total a pagar: C$ " + totalFinal);
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un monto numérico válido.");
            }
        }
    }
}
