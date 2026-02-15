package interfaz;

import com.mongodb.client.*;
import exportarDatosMongoDB.ExportarDatosMongoDB;
import modelo.MongoDBConnection;
import org.bson.Document;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class SwingUI extends JFrame {
    private JTextArea resultadoArea;
    private MongoDatabase database;
    private MongoCollection<Document> peliculasCollection;
    private MongoCollection<Document> clientesCollection;
    private MongoCollection<Document> alquileresCollection;
    private MongoCollection<Document> exportarJsonCollection;

    public SwingUI() {
        // Conectar a MongoDB usando la clase MongoDBConnection
        MongoDBConnection.connect();
        database = MongoDBConnection.getDatabase();
        peliculasCollection = database.getCollection("peliculas");
        clientesCollection = database.getCollection("clientes");
        alquileresCollection = database.getCollection("alquileres");
        exportarJsonCollection = database.getCollection("exportarJson");

        // Configuración de la ventana
        setTitle("Videoclub - Gestión de Películas");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Menú superior
        JMenuBar menuBar = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem exportarJson = new JMenuItem("Exportar a JSON");

        exportarJson.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exportarDatosAJson();
            }
        });

        menuArchivo.add(exportarJson);
        menuBar.add(menuArchivo);
        setJMenuBar(menuBar);

        // Área central para mostrar los resultados
        resultadoArea = new JTextArea();
        resultadoArea.setEditable(false);
        resultadoArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(resultadoArea);
        add(scrollPane, BorderLayout.CENTER);

        // Panel de botones en la parte inferior
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 4, 10, 10)); // 4 filas, 4 columnas

        // Creación de botones con sus eventos
        JButton btnInsertarPelicula = new JButton("Insertar Película");
        JButton btnListarPeliculas = new JButton("Listar Películas");
        JButton btnBuscarPelicula = new JButton("Buscar Película");
        JButton btnModificarPelicula = new JButton("Modificar Película");
        JButton btnListarPorDirector = new JButton("Películas por Director");
        JButton btnListarPorGenero = new JButton("Películas por Género");
        JButton btnListarPorAnio = new JButton("Películas por Año");
        JButton btnEliminarPelicula = new JButton("Eliminar Película");
        JButton btnRegistrarCliente = new JButton("Registrar Cliente");
        JButton btnListarClientes = new JButton("Listar Clientes");
        JButton btnBuscarCliente = new JButton("Buscar Cliente");
        JButton btnModificarCliente = new JButton("Modificar Cliente");
        JButton btnEliminarCliente = new JButton("Eliminar Cliente");
        JButton btnAlquilarPelicula = new JButton("Alquilar Película");
        JButton btnDevolverPelicula = new JButton("Devolver Película");
        JButton btnSalir = new JButton("Salir");

        // Asignación de eventos a los botones
        btnInsertarPelicula.addActionListener(e -> insertarPelicula());
        btnListarPeliculas.addActionListener(e -> listarPeliculas());
        btnBuscarPelicula.addActionListener(e -> buscarPelicula());
        btnModificarPelicula.addActionListener(e -> modificarPelicula());
        btnListarPorDirector.addActionListener(e -> listarPeliculasPorDirector());
        btnListarPorGenero.addActionListener(e -> listarPeliculasPorGenero());
        btnListarPorAnio.addActionListener(e -> listarPeliculasPorAnio());
        btnEliminarPelicula.addActionListener(e -> eliminarPelicula());
        btnRegistrarCliente.addActionListener(e -> registrarCliente());
        btnListarClientes.addActionListener(e -> listarClientes());
        btnBuscarCliente.addActionListener(e -> buscarCliente());
        btnModificarCliente.addActionListener(e -> modificarCliente());
        btnEliminarCliente.addActionListener(e -> eliminarCliente());
        btnAlquilarPelicula.addActionListener(e -> alquilarPelicula());
        btnDevolverPelicula.addActionListener(e -> devolverPelicula());
        btnSalir.addActionListener(e -> System.exit(0));

        // Agregar botones al panel
        panelBotones.add(btnInsertarPelicula);
        panelBotones.add(btnListarPeliculas);
        panelBotones.add(btnBuscarPelicula);
        panelBotones.add(btnModificarPelicula);
        panelBotones.add(btnListarPorDirector);
        panelBotones.add(btnListarPorGenero);
        panelBotones.add(btnListarPorAnio);
        panelBotones.add(btnEliminarPelicula);
        panelBotones.add(btnRegistrarCliente);
        panelBotones.add(btnListarClientes);
        panelBotones.add(btnBuscarCliente);
        panelBotones.add(btnModificarCliente);
        panelBotones.add(btnEliminarCliente);
        panelBotones.add(btnAlquilarPelicula);
        panelBotones.add(btnDevolverPelicula);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void exportarDatosAJson() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar archivo JSON");

        // Establece la extensión JSON como predeterminada
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos JSON (*.json)", "json"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();

            // Asegurarse de que el archivo tenga la extensión ".json"
            String filePath = fileToSave.getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".json")) {
                filePath += ".json";
            }

            // Llamar a la función de exportación con la ruta seleccionada
            ExportarDatosMongoDB.exportarDatos(filePath);

            JOptionPane.showMessageDialog(this, "✅ Archivo exportado con éxito: \n" + filePath, "Exportación Exitosa", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Métodos para manejar la base de datos
    private void listarPeliculas() {
        resultadoArea.setText("📽 LISTA DE PELÍCULAS 📽\n-----------------------------\n");
        FindIterable<Document> peliculas = peliculasCollection.find();
        for (Document pelicula : peliculas) {
            resultadoArea.append(pelicula.getString("titulo") + " | " +
                    pelicula.getString("director") + " | " +
                    pelicula.getInteger("anio", 0) + " | " +
                    pelicula.getString("genero") + "\n");
        }
    }

    private void insertarPelicula() {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la película:");
        String director = JOptionPane.showInputDialog("Ingrese el director:");
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año:"));
        String genero = JOptionPane.showInputDialog("Ingrese el género:");

        Document pelicula = new Document("titulo", titulo)
                .append("director", director)
                .append("anio", anio)
                .append("genero", genero);
        peliculasCollection.insertOne(pelicula);

        JOptionPane.showMessageDialog(this, "Película insertada con éxito.");
    }

    private void buscarPelicula() {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la película:");
        Document pelicula = peliculasCollection.find(new Document("titulo", titulo)).first();

        if (pelicula != null) {
            resultadoArea.setText("📽 PELÍCULA ENCONTRADA 📽\n-----------------------------\n");
            resultadoArea.append(pelicula.getString("titulo") + " | " +
                    pelicula.getString("director") + " | " +
                    pelicula.getInteger("anio", 0) + " | " +
                    pelicula.getString("genero") + "\n");
        } else {
            JOptionPane.showMessageDialog(this, "Película no encontrada.");
        }
    }

    // Métodos vacíos para completar
    private void modificarPelicula() {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la película a modificar:");
        if (titulo != null) {
            MongoCollection<Document> collection = database.getCollection("peliculas");
            Document pelicula = collection.find(new Document("titulo", titulo)).first();
            if (pelicula != null) {
                String nuevoTitulo = JOptionPane.showInputDialog("Ingrese el nuevo título:", pelicula.getString("titulo"));
                String nuevoDirector = JOptionPane.showInputDialog("Ingrese el nuevo director:", pelicula.getString("director"));
                String nuevoAnio = JOptionPane.showInputDialog("Ingrese el nuevo año:", String.valueOf(pelicula.get("anio")));
                String nuevoGenero = JOptionPane.showInputDialog("Ingrese el nuevo género:", pelicula.getString("genero"));

                Document nuevosValores = new Document()
                        .append("titulo", nuevoTitulo)
                        .append("director", nuevoDirector)
                        .append("anio", Integer.parseInt(nuevoAnio)) // Convertir a número antes de guardar
                        .append("genero", nuevoGenero);

                collection.updateOne(new Document("titulo", titulo), new Document("$set", nuevosValores));
                JOptionPane.showMessageDialog(this, "Película modificada exitosamente.");
            } else {
                JOptionPane.showMessageDialog(this, "Película no encontrada.");
            }
        }
    }

    private void listarPeliculasPorDirector() {
        if (database == null) {
            JOptionPane.showMessageDialog(this, "Error: No hay conexión con la base de datos.");
            return;
        }

        String director = JOptionPane.showInputDialog("Ingrese el nombre del director:");

        if (director != null && !director.trim().isEmpty()) {
            MongoCollection<Document> collection = database.getCollection("peliculas");

            // Buscar de forma insensible a mayúsculas y minúsculas
            Pattern pattern = Pattern.compile(director, Pattern.CASE_INSENSITIVE);
            FindIterable<Document> peliculas = collection.find(new Document("director", pattern));

            if (peliculas.iterator().hasNext()) {  // Verificar si hay resultados
                mostrarResultados(peliculas);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontraron películas para ese director.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre de director válido.");
        }
    }

    private void listarPeliculasPorGenero() {
        String genero = JOptionPane.showInputDialog("Ingrese el género:");
        MongoCollection<Document> collection = database.getCollection("peliculas");
        FindIterable<Document> peliculas = collection.find(new Document("genero", genero));
        mostrarResultados(peliculas);
    }

    private void listarPeliculasPorAnio() {
        try {
            String anioStr = JOptionPane.showInputDialog("Ingrese el año:");
            if (anioStr == null || anioStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "El año no puede estar vacío");
                return;
            }

            int anio = Integer.parseInt(anioStr); // Convertimos el año a entero
            MongoCollection<Document> collection = MongoDBConnection.getDatabase().getCollection("peliculas");

            FindIterable<Document> peliculas = collection.find(new Document("anio", anio));
            mostrarResultados(peliculas);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingrese un año válido");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar películas: " + e.getMessage());
        }
    }

    private void eliminarPelicula() {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la película a eliminar:");
        MongoCollection<Document> collection = database.getCollection("peliculas");
        collection.deleteOne(new Document("titulo", titulo));
        JOptionPane.showMessageDialog(this, "Película eliminada exitosamente.");
    }

    private void registrarCliente() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre es obligatorio.");
            return;
        }

        String email;
        do {
            email = JOptionPane.showInputDialog("Ingrese el email del cliente:");

            if (email == null || email.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "El email es obligatorio.");
            } else if (!email.contains("@")) {
                JOptionPane.showMessageDialog(null, "Ingrese un email válido que contenga '@'.");
            }
        } while (email == null || email.trim().isEmpty() || !email.contains("@"));

        String telefono = JOptionPane.showInputDialog("Ingrese el teléfono del cliente:");

        if (telefono == null || telefono.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El teléfono es obligatorio.");
            return;
        }

        MongoCollection<Document> collection = database.getCollection("clientes");

        // Crear documento con los datos del cliente
        Document cliente = new Document("nombre", nombre)
                .append("email", email)
                .append("telefono", telefono);

        // Insertar cliente en la base de datos
        collection.insertOne(cliente);

        JOptionPane.showMessageDialog(null, "Cliente registrado exitosamente.");
    }
    private void listarClientes() {
        MongoCollection<Document> collection = database.getCollection("clientes");
        FindIterable<Document> clientes = collection.find();

        // Crear un StringBuilder para almacenar los datos
        StringBuilder sb = new StringBuilder();
        sb.append("📋 Lista de Clientes:\n\n");

        for (Document doc : clientes) {
            String nombre = doc.getString("nombre");
            String email = doc.getString("email");
            String telefono = doc.getString("telefono");

            // Evitar valores null
            sb.append("🔹 Nombre: ").append(nombre != null ? nombre : "No disponible").append("\n");
            sb.append("📧 Email: ").append(email != null ? email : "No disponible").append("\n");
            sb.append("📞 Teléfono: ").append(telefono != null ? telefono : "No disponible").append("\n");
            sb.append("----------------------------------------\n");
        }

        // Mostrar los clientes en el JTextArea
        resultadoArea.setText(sb.toString());
    }

    private void buscarCliente() {
        String email = JOptionPane.showInputDialog("Ingrese el email del cliente:");
        MongoCollection<Document> collection = database.getCollection("clientes");
        Document cliente = collection.find(new Document("email", email)).first();
        if (cliente != null) {
            JOptionPane.showMessageDialog(this, cliente.toJson());
        } else {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
        }
    }

    private void modificarCliente() {
        String email = JOptionPane.showInputDialog("Ingrese el email del cliente a modificar:");
        MongoCollection<Document> collection = database.getCollection("clientes");

        // Buscar el cliente por email
        Document cliente = collection.find(new Document("email", email)).first();

        if (cliente != null) {
            // Obtener datos actuales y permitir la modificación
            String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre:", cliente.getString("nombre"));
            String nuevoEmail = JOptionPane.showInputDialog("Ingrese el nuevo email:", cliente.getString("email"));
            String nuevoTelefono = JOptionPane.showInputDialog("Ingrese el nuevo teléfono:", cliente.getString("telefono"));

            // Crear documento de actualización
            Document updateFields = new Document()
                    .append("nombre", nuevoNombre)
                    .append("email", nuevoEmail)
                    .append("telefono", nuevoTelefono);

            // Realizar la actualización en MongoDB
            collection.updateOne(new Document("email", email), new Document("$set", updateFields));

            JOptionPane.showMessageDialog(this, "Cliente modificado exitosamente.");

            // Actualizar la lista de clientes en pantalla
            listarClientes();
        } else {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
        }
    }

    private void eliminarCliente() {
        String email = JOptionPane.showInputDialog("Ingrese el email del cliente a eliminar:");
        MongoCollection<Document> collection = database.getCollection("clientes");
        collection.deleteOne(new Document("email", email));
        JOptionPane.showMessageDialog(this, "Cliente eliminado exitosamente.");
    }

    private void alquilarPelicula() {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la película a alquilar:");
        String emailCliente = JOptionPane.showInputDialog("Ingrese el email del cliente:");
        MongoCollection<Document> collection = database.getCollection("alquileres");
        Document alquiler = new Document("titulo", titulo).append("emailCliente", emailCliente).append("fecha", new java.util.Date());
        collection.insertOne(alquiler);
        JOptionPane.showMessageDialog(this, "Película alquilada exitosamente.");
    }

    private void devolverPelicula() {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la película a devolver:");
        String emailCliente = JOptionPane.showInputDialog("Ingrese el email del cliente:");
        MongoCollection<Document> collection = database.getCollection("alquileres");
        collection.deleteOne(new Document("titulo", titulo).append("emailCliente", emailCliente));
        JOptionPane.showMessageDialog(this, "Película devuelta exitosamente.");
    }

    private void mostrarResultados(FindIterable<Document> peliculas) {
        resultadoArea.setText("📽 RESULTADOS 📽\n-----------------------------\n");
        for (Document pelicula : peliculas) {
            resultadoArea.append(pelicula.getString("titulo") + " | " +
                    pelicula.getString("director") + " | " +
                    pelicula.getInteger("anio", 0) + " | " +
                    pelicula.getString("genero") + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingUI().setVisible(true));
    }
}