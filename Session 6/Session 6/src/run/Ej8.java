package run;

import javax.swing.*;

// Solicita un número entero y determina si es par o impar.
public class Ej8 {
    public static void main(String[] args) {
        int num = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero entero:", "Evaluar", JOptionPane.QUESTION_MESSAGE));

        if (num % 2 == 0) {
            JOptionPane.showMessageDialog(null, "El numero ingresado (" + num + ") es par", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "El numero ingresado (" + num + ") es impar", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
