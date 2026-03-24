package run;

import javax.swing.*;

public class Ejercicio1 { // El dilema del Inventario
    public static void main(String[] args) {
        double weight;
        double distance;
        boolean IsFragile;

        weight =
    }

    static double ReadValue(String msg) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, msg, "Datos de envio", JOptionPane.QUESTION_MESSAGE);

            if (input == null) {
                JOptionPane.showMessageDialog(null, "Proceso cancelado por el usuario.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            try {
                double value = Double.parseDouble(input.trim().replace(',', '.'));
            }
        }
    }
}
