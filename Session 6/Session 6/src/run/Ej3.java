package run;

import javax.swing.*;

// Pide usuario y contraseña. Si coinciden con valores predefinidos, muestra 'Acceso permitido', de lo contrario 'Acceso denegado'.
public class Ej3 {
    public static final String USUARIO = "test";
    public static final String PASSWORD = "test123";

    public static void main(String[] args) {
        String u = JOptionPane.showInputDialog(null, "Usuario:", "Login", JOptionPane.QUESTION_MESSAGE);
        String p = JOptionPane.showInputDialog(null, "Contraseña:", "Login", JOptionPane.QUESTION_MESSAGE);

        if (USUARIO.equals(u) && PASSWORD.equals(p)) {
            JOptionPane.showMessageDialog(null, "Acceso permitido", "Login", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Acceso denegado",  "Login", JOptionPane.ERROR_MESSAGE);
        }
    }
}
