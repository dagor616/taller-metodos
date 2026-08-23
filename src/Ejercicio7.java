public class Ejercicio7 {
public static void main(String[] args){
    double[] calificaciones = {4.0, 3.5, 5.0, 2.5};
     double promedio = calcularPromedioClase(calificaciones);
     System.out.println(" el promedio de la clase es:" + promedio);
}
    public static double calcularPromedioClase(double[] calificaciones){
    double suma = 0;
    for (int i=0; i<calificaciones.length; i++){
        suma = suma + calificaciones[i];
    }
return suma/ calificaciones.length;
}

}
