public class Jornada{
    private int fecha;
    private ListaPartidos partidos;
    private Equipo equipoDescansa;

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

    public Equipo getEquipoDescansa() {
        return equipoDescansa;
    }

    public void setEquipoDescansa(Equipo equipoDescansa) {
        this.equipoDescansa = equipoDescansa;
    }

    @Override
    public String toString(){
        return "Fecha " + fecha;
    }
}
