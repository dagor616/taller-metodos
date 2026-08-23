import javax.swing.*;

public class Ejercicio9 {
public static void main(String[] args){
    //retorne un String : "Reprobado" , "Aprobado" o "Excelente" , según
    //rangos que definas tú mismo.
    double nota = Double.parseDouble(JOptionPane.showInputDialog("ingrese la nota")

    );
    String wenas = clasificarNota(nota);
    JOptionPane.showMessageDialog(null, wenas);
}
    public static String clasificarNota(double nota){
               if (nota < 3.0){
                  return "reprobado";
               } else if (nota < 4.5) {
                 return "aprobado";
               }else
                  return "excelente";
    }
}