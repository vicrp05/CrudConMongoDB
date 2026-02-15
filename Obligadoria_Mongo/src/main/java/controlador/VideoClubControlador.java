package controlador;

import exportarDatosMongoDB.ExportarDatosMongoDB;
import exportarDatosMongoDB.ImportarDatosMongoDB;
import metodosDao.PeliculaDAO;
import metodosDao.ClienteDao;
import metodosDao.AlquilerDao;
import modelo.MongoDBConnection;
import modelo.Pelicula;
import modelo.Cliente;
import modelo.Alquiler;

import java.util.Date;
import java.util.Scanner;

public class VideoClubControlador {
    private PeliculaDAO peliculaDAO;
    private ClienteDao clienteDao;
    private AlquilerDao alquilerDao;

    public VideoClubControlador() {
        MongoDBConnection.connect();
        peliculaDAO = new PeliculaDAO();
        clienteDao = new ClienteDao();
        alquilerDao = new AlquilerDao();
    }

    public void procesarOpcion(int opcion, Scanner scanner) {
        switch (opcion) {
            case 1:
                insertarPelicula(scanner);
                break;
            case 2:
                peliculaDAO.listarPeliculas();
                break;
            case 3:
                buscarPelicula(scanner);
                break;
            case 4:
                modificarPelicula(scanner);
                break;
            case 5:
                listarPorDirector(scanner);
                break;
            case 6:
                listarPorGenero(scanner);
                break;
            case 7:
                listarPorAnio(scanner);
                break;
            case 8:
                eliminarPelicula(scanner);
                break;
            case 9:
                registrarCliente(scanner);
                break;
            case 10:
                listarClientes();
                break;
            case 11:
                buscarCliente(scanner);
                break;
            case 12:
                modificarCliente(scanner);
                break;
            case 13:
                eliminarCliente(scanner);
                break;
            case 14:
                alquilarPelicula(scanner);
                break;
            case 15:
                devolverPelicula(scanner);
                break;

            case 16:
                exportarDatosJson();
                break;

            case 17:
                importarDatosJson();
                break;

            case 18:
                cerrarConexion(scanner);
                break;
            default:
                System.out.println("Opción no válida, intenta de nuevo.");
        }
    }



    private void insertarPelicula(Scanner scanner) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Director: ");
        String director = scanner.nextLine();
        System.out.print("Año: ");
        int anio = obtenerEntero(scanner);
        System.out.print("Género: ");
        String genero = scanner.nextLine();

        peliculaDAO.insertarPelicula(new Pelicula(titulo, director, anio, genero));
    }

    private void buscarPelicula(Scanner scanner) {
        System.out.print("Título: ");
        peliculaDAO.buscarPorTitulo(scanner.nextLine());
    }

    private void modificarPelicula(Scanner scanner) {
        System.out.print("Título de la película a modificar: ");
        String tituloModificar = scanner.nextLine();

        System.out.print("Nuevo título: ");
        String nuevoTitulo = scanner.nextLine();
        System.out.print("Nuevo director: ");
        String nuevoDirector = scanner.nextLine();
        System.out.print("Nuevo año: ");
        int nuevoAnio = obtenerEntero(scanner);
        System.out.print("Nuevo género: ");
        String nuevoGenero = scanner.nextLine();

        peliculaDAO.modificarPelicula(tituloModificar, new Pelicula(nuevoTitulo, nuevoDirector, nuevoAnio, nuevoGenero));
    }

    private void listarPorDirector(Scanner scanner) {
        System.out.print("Director: ");
        peliculaDAO.listarPorDirector(scanner.nextLine());
    }

    private void listarPorGenero(Scanner scanner) {
        System.out.print("Género: ");
        peliculaDAO.listarPorGenero(scanner.nextLine());
    }

    private void listarPorAnio(Scanner scanner) {
        System.out.print("Año: ");
        int anio = obtenerEntero(scanner);
        peliculaDAO.listarPorAnio(anio);
    }

    private void eliminarPelicula(Scanner scanner) {
        System.out.print("Título: ");
        peliculaDAO.eliminarPelicula(scanner.nextLine());
    }

    // ------------------- NUEVAS FUNCIONALIDADES -------------------

    private void registrarCliente(Scanner scanner) {
        System.out.print("Nombre del Cliente: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        Cliente cliente = new Cliente(nombre, email, telefono);

        boolean registrado = clienteDao.registrarCliente(cliente);

        if (registrado) {
            System.out.println("Cliente registrado con éxito.");
        }
    }
    public void listarClientes() {
        clienteDao.listarClientes();
    }
    private void buscarCliente(Scanner scanner) {
        System.out.print("Ingrese el email del cliente a buscar: ");
        clienteDao.buscarPorEmail();
    }

    private void modificarCliente(Scanner scanner) {
        clienteDao.modificarCliente();
    }

    private void eliminarCliente(Scanner scanner) {
        clienteDao.eliminarCliente();
    }

    private void alquilarPelicula(Scanner scanner) {
        System.out.print("Nombre del Cliente: ");
        String nombre = scanner.nextLine();
        System.out.print("Email del Cliente: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono del Cliente: ");
        String telefono = scanner.nextLine();
        System.out.print("Título de la Película a Alquilar: ");
        String titulo = scanner.nextLine();

        if (peliculaDAO.existePelicula(titulo)) {
            Alquiler alquiler = new Alquiler(nombre, email, telefono, titulo, new Date());
            alquilerDao.alquilarPelicula(alquiler);
            System.out.println("Película alquilada con éxito.");
        } else {
            System.out.println("Error: La película no existe.");
        }
    }

    private void devolverPelicula(Scanner scanner) {
        System.out.print("Email del Cliente: ");
        String email = scanner.nextLine().trim().toLowerCase();
        System.out.print("Título de la Película a Devolver: ");
        String titulo = scanner.nextLine().trim().toLowerCase();

        if (alquilerDao.devolverPelicula(email, titulo)) {
            System.out.println("✅ Película devuelta con éxito.");
        } else {
            System.out.println("⚠️ Error: No se encontró el alquiler para esta película.");
        }
    }

    private void exportarDatosJson() {
        System.out.println("📤 Exportando datos a JSON...");
        ExportarDatosMongoDB.exportarDatos("backup_mongodb.json");
    }
    private void importarDatosJson() {
        System.out.println("📥 Importando datos desde JSON...");
        ImportarDatosMongoDB.importarDatos("backup_mongodb.json");
    }

    private void cerrarConexion(Scanner scanner) {
        System.out.println("Cerrando conexión con la base de datos...");
        MongoDBConnection.close();
        scanner.close();
        System.exit(0);
    }

    private int obtenerEntero(Scanner scanner) {
        while (true) {
            try {
                int numero = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                return numero;
            } catch (Exception e) {
                System.out.println("Entrada no válida. Ingresa un número entero:");
                scanner.nextLine(); // Limpiar entrada inválida
            }
        }
    }
}