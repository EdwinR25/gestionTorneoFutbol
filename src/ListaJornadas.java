public class ListaJornadas {

    private NodoJornada primero;

    public ListaJornadas() {
        primero = null;
    }

    public NodoJornada getPrimero() {
        return primero;
    }

    public void insertar(Jornada jornada) {
        NodoJornada nuevo =
                new NodoJornada(jornada);
        if(primero == null) {
            primero = nuevo;
        } else {
            NodoJornada aux = primero;
            while(aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }
}