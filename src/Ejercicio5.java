import javax.swing.*;

public class Ejercicio5 {
public static void main(String[] args){
   double nota1 = Double.parseDouble(JOptionPane.showInputDialog("ingrese la n1")
   );
   double nota2 = Double.parseDouble(JOptionPane.showInputDialog("ingrese la n2")
   );

    double promedio = calcularPromedio(nota1, nota2);

    JOptionPane.showMessageDialog(null, "El promedio es: " + promedio);
}
    public static double calcularPromedio(double nota1, double nota2){
        return (nota1+nota2)/2;
    }

    public static double calcularPromedio(double[] notas){
    double suma = 0;
    for (int i = 0;  i < notas.length ; i++){
     suma = suma + notas[i];

    }

        return suma / notas.length;
}
}
