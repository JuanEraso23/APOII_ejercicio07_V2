package context;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        // Menú
        String input = JOptionPane.showInputDialog(
                "MENÚ\n\n"
                + "1. Conversor de Monto\n"
                + "2. Calculadora de Promedios\n"
                + "3. Puntaje del Equipo\n"
                + "4. Verificador de Pares o Impares\n"
                + "5. Salir\n\n"
                + "Ingrese una opción:"
        );
        
        //Atributos
        int dig = Integer.parseInt(input);

        // Opción 1
        if (dig == 1) {
            JOptionPane.showMessageDialog(null, "Conversor de Monto");

            double valor = Double.parseDouble(
                    JOptionPane.showInputDialog("Monto (Pesos Colombianos):")
            );

            double dolar = valor / 19.5;

            JOptionPane.showMessageDialog(
                    null,
                    "Monto (Dólares): " + dolar
            );
        }

        // Opción 2
        else if (dig == 2) {
            JOptionPane.showMessageDialog(null, "Calculadora de Promedios");

            float n1 = Float.parseFloat(
                    JOptionPane.showInputDialog("Ingrese la Nota 1:")
            );

            float n2 = Float.parseFloat(
                    JOptionPane.showInputDialog("Ingrese la Nota 2:")
            );

            float n3 = Float.parseFloat(
                    JOptionPane.showInputDialog("Ingrese la Nota 3:")
            );

            float prom = (n1 + n2 + n3) / 3;

            JOptionPane.showMessageDialog(
                    null,
                    "Promedio: " + prom
            );
        }

        // Opción 3
        else if (dig == 3) {
            JOptionPane.showMessageDialog(null, "Puntaje del Equipo");

            int pg = 5;
            int pp = 3;
            int pe = 2;

            int puntaje = (pg * 3) + (pp * 0) + (pe * 1);

            JOptionPane.showMessageDialog(
                    null,
                    "Puntaje: " + puntaje
            );
        }

        // Opción 4
        else if (dig == 4) {
            JOptionPane.showMessageDialog(
                    null,
                    "Verificador de Pares o Impares"
            );

            int num = Integer.parseInt(
                    JOptionPane.showInputDialog("Digite un Número:")
            );

            if (num % 2 == 0) {
                JOptionPane.showMessageDialog(null, "Par");
            } else {
                JOptionPane.showMessageDialog(null, "Impar");
            }
        }

        // Opción 5
        else if (dig == 5) {
            JOptionPane.showMessageDialog(null, "Salir");
        }

        // Error
        else {
            JOptionPane.showMessageDialog(
                    null,
                    "¡ERROR!\nNo existe dicha opción"
            );
        }
    }
}