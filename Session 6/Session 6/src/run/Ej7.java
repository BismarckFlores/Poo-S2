package run;

import javax.swing.*;

// Solicita un año y determina si es bisiesto o no.
public class Ej7 {
    public static void main(String[] args) {
        int anio = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un año:", "Evaluar", JOptionPane.QUESTION_MESSAGE));

        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 100 == 0 && anio % 400 == 0)) {
            JOptionPane.showMessageDialog(null, "El año " + anio + " es bisiesto", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "El año " + anio + " no es bisiesto", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
