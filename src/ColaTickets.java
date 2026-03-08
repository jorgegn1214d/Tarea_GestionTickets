import java.util.ArrayList;

public class ColaTickets {

    // Atributos
    private ArrayList<Ticket> colatickets;

    // Constructor
    public ColaTickets() {
        colatickets = new ArrayList<>();
    }

    // Método para agregar un ticket a la cola (encolar)
    public void encolar(Ticket ticket) {
        colatickets.add(ticket); // Se agrega al final de la lista
    }

    // Método para remover y retornar el ticket al frente (desencolar)
    public Ticket desencolar() {
        if (estaVacia()) {
            return null;
        }
        return colatickets.remove(0); // Se remueve el primero (FIFO)
    }

    // Método para ver el ticket al frente sin removerlo
    public Ticket verFrente() {
        if (estaVacia()) {
            return null;
        }
        return colatickets.get(0);
    }

    // Método para revisar si la cola está vacía
    public boolean estaVacia() {
        return colatickets.isEmpty();
    }

    // Método opcional: mostrar todos los tickets pendientes
    public void mostrarPendientes() {
        if (estaVacia()) {
            System.out.println("No hay tickets pendientes.");
            return;
        }
        System.out.println("Tickets pendientes:");
        for (Ticket t : colatickets) {
            System.out.println("----------------------");
            System.out.println(t);
        }
    }

    // Método para obtener el tamaño de la cola
    public int getTamaño() {
        return colatickets.size();
    }
}