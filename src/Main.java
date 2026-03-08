import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {

    // Estructuras de datos globales
    private static ColaTickets colaPendientes = new ColaTickets();
    private static ListaTickets listaResueltos = new ListaTickets();

    // Entrada global
    public static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
    private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // ===================== MAIN =====================
    public static void main(String[] args) throws IOException {
        // Solo llamar a la rutina principal
        menuPrincipal();
    }

    // ===================== RUTINA PRINCIPAL =====================
    public static void menuPrincipal() throws IOException {
        int opcion;
        do {
            System.out.println("\n--- Menú principal ---");
            System.out.println("1 - Menú de usuario");
            System.out.println("2 - Menú de administrador");
            System.out.println("0 - Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(entrada.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida, ingrese un número.");
                opcion = -1; // fuerza repetir el menú
            }

            switch(opcion) {
                case 1 -> menuUsuario();
                case 2 -> menuAdministrador();
                case 0 -> System.out.println("Hasta pronto!");
                default -> System.out.println("Selección inválida.");
            }
        } while(opcion != 0);
    }

    // ===================== MENU USUARIO =====================
    private static void menuUsuario() throws IOException {
        int opcion;
        do {
            System.out.println("\n--- Menú Usuario ---");
            System.out.println("1 - Crear ticket");
            System.out.println("2 - Buscar ticket resuelto");
            System.out.println("0 - Volver");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(entrada.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida, ingrese un número.");
                opcion = -1;
            }

            switch(opcion) {
                case 1 -> crearTicket();
                case 2 -> buscarTicket();
                case 0 -> {}
                default -> System.out.println("Selección inválida.");
            }
        } while(opcion != 0);
    }

    // ===================== CREAR TICKET =====================
    private static void crearTicket() throws IOException {
        System.out.print("Nombre completo: ");
        String nombre = entrada.readLine();

        System.out.print("Descripción del ticket: ");
        String descripcion = entrada.readLine();

        char prioridad;
        while (true) {
            System.out.print("Prioridad (A/B/C): ");
            String input = entrada.readLine().toUpperCase();
            if (input.length() == 1 && "ABC".contains(input)) {
                prioridad = input.charAt(0);
                break;
            } else {
                System.out.println("Prioridad inválida. Intente de nuevo.");
            }
        }

        LocalDate fechaCreacion = LocalDate.now(); // Fecha actual
        Ticket t = new Ticket(descripcion, nombre, prioridad, fechaCreacion);
        colaPendientes.encolar(t);

        System.out.println("Ticket creado con ID: " + t.getId());
    }

    // ===================== BUSCAR TICKET =====================
    private static void buscarTicket() throws IOException {
        System.out.print("Ingrese ID del ticket a buscar: ");
        int id;
        try {
            id = Integer.parseInt(entrada.readLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
            return;
        }

        Ticket t = listaResueltos.buscarPorId(id);
        if (t != null) {
            System.out.println("\n" + t);
        } else {
            System.out.println("El ticket #" + id + " está pendiente o no existe.");
        }
    }

    // ===================== MENU ADMINISTRADOR =====================
    private static void menuAdministrador() throws IOException {
        int opcion;
        do {
            System.out.println("\n--- Menú Administrador ---");
            System.out.println("1 - Ver ticket al frente de la cola");
            System.out.println("2 - Resolver ticket al frente");
            System.out.println("0 - Volver");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(entrada.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida, ingrese un número.");
                opcion = -1;
            }

            switch(opcion) {
                case 1 -> verFrente();
                case 2 -> resolverTicket();
                case 0 -> {}
                default -> System.out.println("Selección inválida.");
            }
        } while(opcion != 0);
    }

    // ===================== VER TICKET AL FRENTE =====================
    private static void verFrente() {
        Ticket t = colaPendientes.verFrente();
        if (t == null) {
            System.out.println("No hay tickets pendientes.");
        } else {
            System.out.println("\n" + t);
        }
    }

    // ===================== RESOLVER TICKET =====================
    private static void resolverTicket() throws IOException {
        if (colaPendientes.estaVacia()) {
            System.out.println("No hay tickets pendientes.");
            return;
        }

        Ticket t = colaPendientes.desencolar();
        LocalDate fechaResolucion = LocalDate.now();
        t.resolver(fechaResolucion);
        listaResueltos.agregar(t);

        System.out.println("Ticket #" + t.getId() + " resuelto.");
    }
}