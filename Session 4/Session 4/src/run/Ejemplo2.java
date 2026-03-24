package run;

import javax.swing.*;

public class Ejemplo2 {
    public static void main(String[] args) {
        int number;

        number = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número:", JOptionPane.OK_OPTION));

        String table = "Tabla de multiplicar del " + number + ":\n";
        for (int i  = 1; i <= 12; i++) {
            table += number + " x " + i + " = " + (number * i) + "\n";
        }

        JOptionPane.showMessageDialog(null, table);
    }
}
