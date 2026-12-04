import java.util.Scanner;

public class GestorProductos {
    private Producto[] productosExistentes;
    private Producto producto;
    private int contador;
    private Scanner scanner;

    public GestorProductos() {
        this.productosExistentes = new Producto[50]; // Capacidad inicial máxima
        this.contador = 0;
        this.scanner = new Scanner(System.in);
    }

    // Registra un nuevo producto solicitando datos por consola
    public void registrarProducto() {
        if (contador >= productosExistentes.length) {
            System.out.println("No se pueden registrar más productos, capacidad agotada.");
            return;
        }

        System.out.print("Ingrese el ID del producto: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();

        this.producto = new Producto(id, nombre);
        this.productosExistentes[contador] = this.producto;
        contador++;

        System.out.println("¡Producto registrado con éxito!");
    }

    // Muestra todos los productos guardados en el arreglo
    public void visualizarProductos() {
        if (contador == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }

        System.out.println("\n--- Lista de Productos ---");
        for (int i = 0; i < contador; i++) {
            System.out.println(productosExistentes[i]);
        }
    }

    // Busca un producto por su identificador
    public void buscarProductos(int idProducto) {
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (productosExistentes[i].getId() == idProducto) {
                System.out.println("Producto encontrado: " + productosExistentes[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún producto con el ID " + idProducto);
        }
    }
}