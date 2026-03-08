public class NodoLista {

    private Ticket ticket;      // El ticket que contiene este nodo
    private NodoLista siguiente; // Referencia al siguiente nodo en la lista

    // Constructor
    public NodoLista(Ticket ticket) {
        this.ticket = ticket;
        this.siguiente = null; // Inicialmente no apunta a ningún nodo
    }

    // Getters y Setters
    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public NodoLista getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLista siguiente) {
        this.siguiente = siguiente;
    }
}