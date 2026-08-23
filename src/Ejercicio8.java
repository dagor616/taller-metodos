public class Ejercicio8 {
    public static void main(String[] args) {

        int[] tabla = generarTablaMultiplicar(10);

        System.out.println("Tabla del 10:");

        for (int i = 0; i < tabla.length; i++) {
            System.out.println(tabla[i]);

        }

    }

    public static int[] generarTablaMultiplicar(int numero) {
        int[] tabla = new int[10];
        for (int i = 0; i < tabla.length; i++) {
            tabla[i] = (i + 1) * numero;
        }
        return tabla;
    }
}

