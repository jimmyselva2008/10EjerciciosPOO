import javax.swing.*;

public class salario {
    public static void main(String[] args) {
        // Solicitar el salario actual
        String input = JOptionPane.showInputDialog("Introduce el salario del trabajador (C$):");

        if (input != null && !input.isEmpty()) {
            try {
                double salario = Double.parseDouble(input);
                double bono = 0;
                double salarioTotal;

                if (salario < 8000) {
                    bono = 500;
                    salarioTotal = salario + bono;
                    JOptionPane.showMessageDialog(null,
                            "Salario base: C$ " + salario +
                                    "\nBono aplicado: C$ 500" +
                                    "\nSalario total a recibir: C$ " + salarioTotal);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Salario base: C$ " + salario +
                                    "\nNo aplica para el bono de C$ 500." +
                                    "\nSalario total: C$ " + salario);
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Por favor, introduce un monto válido.");
            }
        }
    }
}
