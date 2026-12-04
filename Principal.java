import java.util.Scanner;

public class Principal {
    private GestorProductos gestor;

    public Principal() {
        this.gestor = new GestorProductos();
    }

    public static void main(String[] args) {
        Principal app = new Principal();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Visualizar Productos");
            System.out.println("3. Buscar Producto por ID");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    app.gestor.registrarProducto();
                    break;
                case 2:
                    app.gestor.visualizarProductos();
                    break;
                case 3:
                    System.out.print("Ingrese el ID a buscar: ");
                    int id = sc.nextInt();
                    app.gestor.buscarProductos(id);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}