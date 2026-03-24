package run;

import javax.swing.*;

// Dado un puntaje (0–100), clasifica: 90–100 Excelente, 70–89 Bueno, 60–69 Regular, <60 Deficiente.
public class Ej9 {
    public static void main(String[] args) {
        int nota = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un puntaje (0-100):", "Evaluar", JOptionPane.QUESTION_MESSAGE));

        String resultado;
        switch (nota / 10) {
            case 10:
            case 9:
                resultado = "Excelente";
                break;
            case 8:
            case 7:
                resultado = "Bueno";
                break;
            case 6:
                resultado = "Regular";
                break;
            default:
                resultado = "Deficiente";
                break;
        }

        JOptionPane.showMessageDialog(null, "Calificación: (" + nota + ") - " + resultado, "Evaluar", JOptionPane.INFORMATION_MESSAGE);
    }
}
