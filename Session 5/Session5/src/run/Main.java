package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Leer un numero del 1 al 7 y decir el dia
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero del 1 al 7: "));
        String Ndia = "";

        switch (dia) {
            case 1:
                Ndia = "Domingo";
                break;
            case 2:
                Ndia = "Lunes";
                break;
            case 3:
                Ndia = "Martes";
                break;
            case 4:
                Ndia = "Miercoles";
                break;
            case 5:
                Ndia = "Jueves";
                break;
            case 6:
                Ndia = "Viernes";
                break;
            case 7:
                Ndia = "Sabado";
                break;
            default:
                JOptionPane.showMessageDialog(null, "Numero no valido", "Error", JOptionPane.ERROR_MESSAGE);
                break;
        }

        if (!Ndia.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El dia es: " + Ndia, "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
