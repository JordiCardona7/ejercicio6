import java.util.List;
import java.util.Scanner;

public class Vista {
    private final CatalogoController controller;
    private final Scanner sc = new Scanner(System.in);

    public Vista(CatalogoController controller) {
        this.controller = controller;
    }

    public void mostrarMenu() {
        int opcion = -1;

        do {
            System.out.println("Q desea hacer");
            System.out.println("1. Listar todos los equipos");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Ordenar por consumo (Descendente)");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> listar();
                case 2 -> buscarPorId();
                case 3 -> buscarPorNombre();
                case 4 -> ordenar();
                case 5 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    private void listar() {
        List<String> items = controller.listarComoTexto();
        for (String item : items) {
            System.out.println(item);
        }
    }

    private void buscarPorId() {
        System.out.print("Ingrese el ID del dispositivo: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            System.out.println(controller.buscarPorId(id));
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un número válido.");
        }
    }

    private void buscarPorNombre() {
        System.out.print("Ingrese el nombre exacto: ");
        String nombre = sc.nextLine();
        System.out.println(controller.buscarPorNombre(nombre));
    }

    private void ordenar() {
        List<String> ordenados = controller.ordenarPorConsumoComoTexto();
        for (String item : ordenados) {
            System.out.println(item);
        }
    }
}