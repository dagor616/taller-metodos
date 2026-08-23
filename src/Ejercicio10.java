import java.util.ArrayList;

public class Ejercicio10 {

    public static void main(String[] args) {

        ArrayList<Producto> productos = new ArrayList<>();

        agregarProducto(productos, "Ps Vita", 50000, 2);
        agregarProducto(productos, "Cepillo dental", 80000, 1);
        agregarProducto(productos, "Labubu", 120000, 3);

        mostrarInventario(productos);

        double total = calcularValorTotalInventario(productos);

        System.out.println("valor total del inventario: " + total);
    }

    public static void agregarProducto(ArrayList<Producto> productos, String nombre, double precio, int cantidad) {

        Producto producto = new Producto();

        producto.nombre = nombre;
        producto.precio = precio;
        producto.cantidad = cantidad;

        productos.add(producto);
    }

    public static double calcularValorTotalInventario(ArrayList<Producto> productos) {
        double total = 0;

        for (Producto producto : productos) {
            total = total + (producto.precio * producto.cantidad);
        }

        return total;
    }

    public static void mostrarInventario(ArrayList<Producto> productos) {

        for (Producto producto : productos) {
            System.out.println("producto: " + producto.nombre);
            System.out.println("precio: " + producto.precio);
            System.out.println("cantidad: " + producto.cantidad);
            System.out.println("/$/$/$/$/$/$/$/$/$/");
        }
    }
}

class Producto {
    String nombre;
    double precio;
    int cantidad;
}