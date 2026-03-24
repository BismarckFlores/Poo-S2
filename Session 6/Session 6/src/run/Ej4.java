package run;

import javax.swing.*;

// Pide un número e indica si es positivo, negativo o igual a cero.
public class Ej4 {
    public static void main(String[] args) {
        int num = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero:", "Evaluar", JOptionPane.QUESTION_MESSAGE));

        if (num > 0) {
            JOptionPane.showMessageDialog(null, "El numero ingresado (" + num + ") es positivo", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        } else if (num < 0) {
            JOptionPane.showMessageDialog(null, "El numero ingresado (" + num + ") es negativo", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "El numero ingresado (" + num + ") es igual a cero", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
