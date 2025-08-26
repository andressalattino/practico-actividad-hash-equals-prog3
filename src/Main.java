import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<Producto> lista = new ArrayList<>();

        Producto p1 = new Producto("001", "Mouse", 1500);
        Producto p2 = new Producto("002", "Teclado", 2500);
        Producto p3 = new Producto("001", "Mouse Gamer", 2000); // mismo código que p1

        // Agregamos evitando duplicados con contains()
        agregarProducto(lista, p1);
        agregarProducto(lista, p2);
        agregarProducto(lista, p3);

        // Mostrar lista
        for (Producto p : lista) {
            System.out.println(p);
        }
    }

    private static void agregarProducto(List<Producto> lista, Producto p) {
        if (!lista.contains(p)) {
            lista.add(p);
            System.out.println("Agregado: " + p);
        } else {
            System.out.println("El producto con código " + p.toString() + " ya existe en la lista.");
        }
    }
}

