import javax.swing.*;

public class notas {
    public static void main(String[] args) {
        try {
            //Solicitar las 3 notas al usuario
            String n1 = JOptionPane.showInputDialog("Introduce la Nota 1:");
            String n2 = JOptionPane.showInputDialog("Introduce la Nota 2:");
            String n3 = JOptionPane.showInputDialog("Introduce la Nota 3:");

            double nota1 = Double.parseDouble(n1);
            double nota2 = Double.parseDouble(n2);
            double nota3 = Double.parseDouble(n3);

            //Calcular el promedio
            double promedio = (nota1 + nota2 + nota3) / 3;

            //Determinar si aprueba o reprueba
            String mensajeBase = "Tu promedio es: " + String.format("%.2f", promedio) + "\n";

            if (promedio >= 70) {
                JOptionPane.showMessageDialog(null, mensajeBase + "Estado: ¡APROBADO!");
            } else {
                JOptionPane.showMessageDialog(null, mensajeBase + "Estado: REPROBADO.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Por favor ingresa números válidos.");
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Operación cancelada.");
        }
    }
}
