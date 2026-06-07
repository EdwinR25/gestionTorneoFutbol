public class Equipo {
    private String nombre;
    private String color;
    private String estadio;
    private ListaJugadores jugadores;

    public Equipo(String nombre, String color, String estadio) {
        this.nombre = nombre;
        this.color = color;
        this.estadio = estadio;
        this.jugadores = new ListaJugadores();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getEstadio() {
        return estadio;
    }

    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }

    public ListaJugadores getJugadores() {
        return jugadores;
    }

    @Override
    public String toString() {
        return nombre;
    }
}