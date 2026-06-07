public class ListaEquipos {

    private NodoEquipo primero;

    public ListaEquipos() {
        this.primero = null;
    }

    public void insertar(Equipo equipo) {
        NodoEquipo nuevo = new NodoEquipo(equipo);
        if (primero == null) {
            primero = nuevo;
        } else {
            NodoEquipo aux = primero;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public NodoEquipo getPrimero() {
        return primero;
    }

    public Equipo buscar(String nombre) {
        NodoEquipo aux = primero;
        while (aux != null) {
            if (aux.getEquipo().getNombre().equalsIgnoreCase(nombre)) {
                return aux.getEquipo();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public int contar() {
        int contador = 0;
        NodoEquipo aux = primero;
        while (aux != null) {
            contador++;
            aux = aux.getSiguiente();
        }
        return contador;
    }
}