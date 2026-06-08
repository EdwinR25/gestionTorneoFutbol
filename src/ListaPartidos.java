public class ListaPartidos {

    private NodoPartido primero;

    public ListaPartidos() {
        primero = null;
    }

    public NodoPartido getPrimero() {
        return primero;
    }

    public void insertar(Partido partido) {
        NodoPartido nuevo = new NodoPartido(partido);
        if(primero == null) {
            primero = nuevo;
        } else {
            NodoPartido aux = primero;
            while(aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public int contar() {
        int contador = 0;
        NodoPartido aux = primero;
        while (aux != null) {
            contador++;
            aux = aux.getSiguiente();
        }
        return contador;
    }
}