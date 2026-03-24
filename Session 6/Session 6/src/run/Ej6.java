package run;

import javax.swing.*;

// Solicita dos números e indica cuál es mayor o si son iguales.
public class Ej6 {
    public static void main(String[] args) {
        int num1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el primer numero:", "Comparar", JOptionPane.QUESTION_MESSAGE));
        int num2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el segundo numero:", "Comparar", JOptionPane.QUESTION_MESSAGE));

        if (num1 > num2) {
            JOptionPane.showMessageDialog(null, "El numero 1 mayor es: " + num1, "Comparar", JOptionPane.INFORMATION_MESSAGE);
        } else if (num2 > num1) {
            JOptionPane.showMessageDialog(null, "El numero 2 mayor es: " + num2, "Comparar", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Los numeros ingresados son iguales: " + num1, "Comparar", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
