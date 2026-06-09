public class ListaJugadores {

    private NodoJugador primero;

    public ListaJugadores(){
        primero = null;
    }

    public NodoJugador getPrimero() {
        return primero;
    }

    public void insertar(Jugador jugador) {
        NodoJugador nuevo =
                new NodoJugador(jugador);
        if(primero == null) {
            primero = nuevo;
        } else {
            NodoJugador aux = primero;
            while(aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public void mostrar() {
        NodoJugador aux = primero;
        while(aux != null) {
            System.out.println(aux.getJugador().getNombre());
            aux = aux.getSiguiente();
        }
    }
}
