public class Ejercicio6 {
    //mostrarBoletin() no es static porque necesita la nota de un estudiante específico.
    // compararNotas() sí es static porque solo necesita las dos notas
    // que recibe para compararlas y no depende de ningún estudiante.
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();

        estudiante.nota = 4.5;

        estudiante.mostrarBoletin();

        double mayor = Estudiante.compararNotas(3.5, 4.2);
        System.out.println("La nota mayor es: " + mayor);
    }

}

class Estudiante {
    double nota;

    public void mostrarBoletin() {
     System.out.println("nota estudiante" + this.nota);


    }

    public static double compararNotas(double n1, double n2) {
        if (n1 < n2) {
            return n2;
        } else if (n1 > n2) {
            return n1;
        } else {
            return n1;
        }
    }
}