package run;

import javax.swing.*;

// Pide la edad de una persona y muestra si es mayor o menor de edad (≥ 18).
public class Ej5 {
    public static void main(String[] args) {
        int edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese su edad:", "Evaluar", JOptionPane.QUESTION_MESSAGE));

        if (edad < 18) {
            JOptionPane.showMessageDialog(null, "Usted es menor de edad", "Evaluar", JOptionPane.ERROR_MESSAGE);
        }
        else {
            JOptionPane.showMessageDialog(null, "Usted es mayor de edad", "Evaluar", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
