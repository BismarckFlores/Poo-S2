package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        int age;
        float salary;
        String name;
        String msn;

        name = JOptionPane.showInputDialog("Ingrese su nombre:");
        msn = "Bienvenido: " + name + "\n";

        age = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad:", JOptionPane.OK_OPTION));
        if (age >= 18) {
            msn += "Su edad es mayor a 18, ya puede ir a preso\n";
        } else {
            msn += "Eres menor de edad\n";
        }

        salary = Float.parseFloat(JOptionPane.showInputDialog("Ingrese su salario:", JOptionPane.OK_OPTION));
        msn += "Su salario es: " + salary;

        JOptionPane.showMessageDialog(null, msn);
    }
}
