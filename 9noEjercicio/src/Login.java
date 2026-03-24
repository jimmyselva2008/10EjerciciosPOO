import javax.swing.*;

public class Login {
    public static void main(String[] args) {
        // Definit usuario y contra
        String usuarioCorrecto = "admin";
        String claveCorrecta = "12345";

        // Solicitar datos al usuario
        String user = JOptionPane.showInputDialog("Introduce el usuario:");
        String pass = JOptionPane.showInputDialog("Introduce la contraseña:");

        // Verificar si los campos no son nulos (si no presionó Cancelar)
        if (user != null && pass != null) {


            if (user.equals(usuarioCorrecto) && pass.equals(claveCorrecta)) {
                JOptionPane.showMessageDialog(null, "✅ Acceso permitido. ¡Bienvenido!");
            } else {
                JOptionPane.showMessageDialog(null, "❌ Acceso denegado. Usuario o clave incorrectos.");
            }

        }
    }
}
