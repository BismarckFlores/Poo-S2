package run;

import javax.swing.*;

// Si el total de compra es mayor a 1000 córdobas, aplica un 10% de descuento; si no, no aplica descuento.
public class Ej1 {
    public static void main(String[] args) {
        double compra = 0;

        compra = Double.parseDouble(JOptionPane.showInputDialog("Digite la cantidad de su compra"));

        if (compra > 1000) {
            compra = compra - (compra * 0.1);
            JOptionPane.showMessageDialog(null, "Su compra es de" + compra + "y aplica para descuento del 10%");
            return;
        }

        JOptionPane.showMessageDialog(null, "Su compra es de" + compra + "y no aplica para descuento");
    }
}
