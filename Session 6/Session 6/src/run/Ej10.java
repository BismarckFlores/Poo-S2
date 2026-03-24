package run;

import javax.swing.*;

// Si un trabajador gana menos de 8000 córdobas, recibe un bono de 500; si gana más, no recibe bono.
public class Ej10 {
    public static void main(String[] args) {
        double salario = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el salario del trabajador:", "Evaluar", JOptionPane.QUESTION_MESSAGE));
        double bono = (salario < 8000) ? 500 : 0;
        double total;

        total = salario + bono;

        String msg = "Salario base C$: " + salario + "\n" +
                     "Bono: C$ " + bono + "\n" +
                     "Salario total: C$ " + total;

        JOptionPane.showMessageDialog(null, msg, "Evaluar", JOptionPane.INFORMATION_MESSAGE);
    }
}
