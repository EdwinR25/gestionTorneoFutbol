import java.util.ArrayList;

public class Jornada{
    private int fecha;
    private ArrayList<Partido> partidos;

    public Jornada(int fecha) {
        this.fecha = fecha;
        this.partidos = new ArrayList<>();
    }

    public int getFecha(){
        return fecha;
    }
    public ArrayList<Partido> getPartidos(){
        return partidos;
    }
}
