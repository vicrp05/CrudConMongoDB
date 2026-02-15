package vista;
import controlador.VideoClubControlador;  // Asegúrate de que la ruta es correcta
import java.util.Scanner;

public class VideoClubVista {
    private VideoClubControlador controller;
    private Scanner scanner;

    public VideoClubVista() {
        controller = new VideoClubControlador(); // Aquí fallaría si la clase no existe
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n=====================================");
            System.out.println("        🎬 GESTIÓN DE VIDEOCLUB       ");
            System.out.println("=====================================");
            System.out.println("1️⃣  Insertar Película");
            System.out.println("2️⃣  Listar Películas");
            System.out.println("3️⃣  Buscar Película");
            System.out.println("4️⃣  Modificar Película");
            System.out.println("5️⃣  Listar por Director");
            System.out.println("6️⃣  Listar por Género");
            System.out.println("7️⃣  Listar por Año");
            System.out.println("8️⃣  Eliminar Película");
            System.out.println("9️⃣  Registrar Cliente");
            System.out.println("🔟  Listar Clientes");
            System.out.println("1️⃣1️⃣  Buscar Cliente");
            System.out.println("1️⃣2️⃣  Modificar Cliente");
            System.out.println("1️⃣3️⃣  Eliminar Cliente");
            System.out.println("1️⃣4️⃣  Alquilar Película");
            System.out.println("1️⃣5️⃣  Devolver Película");
            System.out.println("1️⃣6️⃣  📤 Exportar datos a JSON");
            System.out.println("1️⃣7️⃣  📥 Importar datos desde JSON");
            System.out.println("1️⃣8️⃣  🚪 Salir");
            System.out.println("=====================================");
            System.out.print("Selecciona una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            if (opcion == 18) {
                System.out.println("\n🔴 Saliendo del sistema... ¡Hasta pronto!");
                break;
            }

            controller.procesarOpcion(opcion, scanner);
        }
        scanner.close(); // Cierra el scanner al salir
    }
}