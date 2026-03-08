import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ticket {

    // Atributos
    private static int cantidad = 0; // Contador global de tickets
    private int id;
    private String descripcion;
    private String nombreCreador;
    private char prioridad; // Por ejemplo: 'A', 'B', 'C'
    private LocalDate fechaCreacion;
    private LocalDate fechaResolucion;

    // Constructor
    public Ticket(String descripcion, String nombreCreador, char prioridad, LocalDate fechaCreacion) {
        cantidad++;                 // Incrementa contador global
        this.id = cantidad;         // ID único consecutivo
        this.descripcion = descripcion;
        this.nombreCreador = nombreCreador;
        this.prioridad = prioridad;
        this.fechaCreacion = fechaCreacion;
        this.fechaResolucion = null; // Todavía no se resolvió
    }

    // Método para marcar el ticket como resuelto
    public void resolver(LocalDate fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    // Getters
    public static int getCantidad() {
        return cantidad;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNombreCreador() {
        return nombreCreador;
    }

    public char getPrioridad() {
        return prioridad;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDate getFechaResolucion() {
        return fechaResolucion;
    }

    // Setters
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setNombreCreador(String nombreCreador) {
        this.nombreCreador = nombreCreador;
    }

    public void setPrioridad(char prioridad) {
        this.prioridad = prioridad;
    }

    // toString para mostrar ticket
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "ID: " + id +
                "\nCreador: " + nombreCreador +
                "\nDescripcion: " + descripcion +
                "\nPrioridad: " + prioridad +
                "\nFecha creacion: " + fechaCreacion.format(fmt) +
                "\nFecha resolucion: " + (fechaResolucion != null ? fechaResolucion.format(fmt) : "Pendiente");
    }
}