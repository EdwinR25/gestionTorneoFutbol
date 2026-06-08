public class Jornada{
    private int fecha;
    private ListaPartidos partidos;

    public Jornada(int fecha) {
        this.fecha = fecha;
        this.partidos = new ListaPartidos();
    }

    public int getFecha(){
        return fecha;
    }

    public void setFecha(int fecha){
        this.fecha = fecha;
    }

    public ListaPartidos getPartidos(){
        return partidos;
    }

    @Override
    public String toString(){
        return "Fecha " + fecha;
    }
}
