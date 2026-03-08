public class ListaTickets {

    private NodoLista primero; // Cabeza de la lista enlazada

    // Constructor
    public ListaTickets() {
        primero = null;
    }

    // Método para agregar un ticket al final de la lista
    public void agregar(Ticket ticket) {
        NodoLista nuevo = new NodoLista(ticket);
        if (primero == null) {
            primero = nuevo;
        } else {
            NodoLista actual = primero;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }

    // Método para buscar un ticket por ID
    public Ticket buscarPorId(int id) {
        NodoLista actual = primero;
        while (actual != null) {
            if (actual.getTicket().getId() == id) {
                return actual.getTicket();
            }
            actual = actual.getSiguiente();
        }
        return null; // No se encontró
    }

    // Método para verificar si la lista está vacía
    public boolean estaVacia() {
        return primero == null;
    }

    // Método opcional: mostrar todos los tickets resueltos
    public void mostrarTodos() {
        if (estaVacia()) {
            System.out.println("No hay tickets resueltos.");
            return;
        }
        System.out.println("Tickets resueltos:");
        NodoLista actual = primero;
        while (actual != null) {
            System.out.println("----------------------");
            System.out.println(actual.getTicket());
            actual = actual.getSiguiente();
        }
    }
}