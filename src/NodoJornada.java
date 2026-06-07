public class NodoJornada {

    private Jornada jornada;
    private NodoJornada siguiente;

    public NodoJornada(Jornada jornada) {
        this.jornada = jornada;
        this.siguiente = null;
    }

    public Jornada getJornada() {
        return jornada;
    }

    public NodoJornada getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoJornada siguiente) {
        this.siguiente = siguiente;
    }
}