package run;

import javax.swing.*;

// Un estudiante universitario ingresa sus 3 notas. Determina si aprueba (≥ 70) o reprueba.
public class Ej2 {
    static double promedio(int[] lista) {
        int sum = 0;
        for (int i : lista) sum += i;

        return (double) sum / lista.length;
    }

    public static void main(String[] args) {
        int[] notas = new int[3];

        for (int i = 0; i < 3; i++)
        {
            notas[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite su nota  #" + (i + 1) + ":"));
        }

        double prom = promedio(notas);
        JOptionPane.showMessageDialog(
                null,
                "Promedio de notas: " + String.format("%.2f", prom) + "\n" + (prom >= 70 ? "Aprobado" : "Reprobado")
        );
    }
}
