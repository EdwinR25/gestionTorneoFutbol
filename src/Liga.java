import javax.swing.*;
import java.io.*;

public class Liga {
    private ListaEquipos listaEquipos;
    private ListaJornadas listaJornadas;

    public Liga(){
        listaEquipos = new ListaEquipos();
        listaJornadas = new ListaJornadas();
    }

    public ListaEquipos getEquipos(){
        return listaEquipos;
    }

    public ListaJornadas getJornadas(){
        return listaJornadas;
    }

    public void generarCalendario(){
        listaJornadas = new ListaJornadas();
        boolean impar = false;
        int cantidad = listaEquipos.contar();
        if(cantidad < 2){
            return;
        }
        if(cantidad % 2 != 0){
            impar = true;
            cantidad++;
        }

        Equipo[] equipos = new Equipo[cantidad];
        NodoEquipo aux = listaEquipos.getPrimero();
        int i = 0;
        int fecha = 0;
        while(aux != null){
            equipos[i] = aux.getEquipo();
            i++;
            aux = aux.getSiguiente();
        }
        if(impar){
            equipos[cantidad-1] = new Equipo("Descansa","","");
        }

        int jornadasIda = cantidad - 1;
        Jornada jornada1 = new Jornada(1);
        for (int j = 0; j < jornadasIda; j++) {
            Jornada jornada = new Jornada(fecha + 1);
            for (int k = 0; k < cantidad/2; k++) {
                Equipo local = equipos[k];
                Equipo visitante = equipos[cantidad -1 -k];
                if(!local.getNombre().equals("Descansa") && !visitante.getNombre().equals("Descansa")){
                    Partido partido = new Partido(local, visitante);
                    jornada.getPartidos().insertar(partido);
                }
                if(visitante.getNombre().equals("Descansa")){
                    jornada.setEquipoDescansa(local);
                }
                if(local.getNombre().equals("Descansa")){
                    jornada.setEquipoDescansa(visitante);
                }
            }
            listaJornadas.insertar(jornada);
            Equipo ultimo = equipos[cantidad -1];
            for (int r = cantidad -1; r > 1; r--){
                equipos[r] = equipos[r-1];
            }
            equipos[1] = ultimo;
            fecha++;
        }
        NodoJornada auxJornada = listaJornadas.getPrimero();
        for(int j = 0; j < jornadasIda; j++){
            Jornada jornadaIda = auxJornada.getJornada();
            Jornada jornadaVuelta = new Jornada(fecha +1);
            jornadaVuelta.setEquipoDescansa(jornadaIda.getEquipoDescansa());
            NodoPartido auxPartido = jornadaIda.getPartidos().getPrimero();
            while(auxPartido != null){
                Partido ida = auxPartido.getPartido();
                Partido vuelta = new Partido(ida.getVisitante(), ida.getLocal());
                jornadaVuelta.getPartidos().insertar(vuelta);
                auxPartido = auxPartido.getSiguiente();
            }
            listaJornadas.insertar(jornadaVuelta);
            auxJornada = auxJornada.getSiguiente();
            fecha++;
        }
    }

    public void calcularTabla(){
        NodoEquipo auxEquipo = listaEquipos.getPrimero();
        while(auxEquipo != null){
            Equipo equipo = auxEquipo.getEquipo();
            equipo.setDerrotas(0);
            equipo.setEmpates(0);
            equipo.setVictorias(0);
            equipo.setPuntos(0);
            equipo.setGolesFavor(0);
            equipo.setGolesContra(0);
            auxEquipo = auxEquipo.getSiguiente();
        }
        NodoJornada auxJornada = listaJornadas.getPrimero();
        while(auxJornada != null){
            Jornada jornada = auxJornada.getJornada();
            NodoPartido auxPartido = jornada.getPartidos().getPrimero();
            while(auxPartido != null){
                Partido partido = auxPartido.getPartido();
                if(partido.isJugado()){
                    actualizarEstadisticas(partido);
                }
                auxPartido = auxPartido.getSiguiente();
            }
            auxJornada = auxJornada.getSiguiente();
        }
    }

    public void actualizarEstadisticas(Partido partido){
        Equipo local = partido.getLocal();
        Equipo visitante = partido.getVisitante();

        int goleslocal = partido.getGolesLocal();
        int golesVisitante = partido.getGolesVisitante();

        local.setPartidosJugados(local.getPartidosJugados() + 1);
        visitante.setPartidosJugados(visitante.getPartidosJugados() + 1);

        local.setGolesFavor(local.getGolesFavor() + goleslocal);
        visitante.setGolesFavor(visitante.getGolesFavor() + golesVisitante);

        local.setGolesContra(local.getGolesContra() + golesVisitante);
        visitante.setGolesContra(visitante.getGolesContra() + goleslocal);

        if(goleslocal > golesVisitante){
            local.setVictorias(local.getVictorias() + 1);
            visitante.setDerrotas(visitante.getDerrotas() + 1);
            local.setPuntos(local.getPuntos() + 3);
        } else if(goleslocal < golesVisitante){
            visitante.setVictorias(visitante.getVictorias() + 1);
            local.setDerrotas(local.getDerrotas() + 1);
            visitante.setPuntos(visitante.getPuntos() + 3);
        } else {
            local.setEmpates(local.getEmpates() + 1);
            visitante.setEmpates(visitante.getEmpates() + 1);
            local.setPuntos(local.getPuntos() + 1);
            visitante.setPuntos(visitante.getPuntos() + 1);
        }
    }

    public Equipo buscarEquipo(String nombre){
        NodoEquipo aux = listaEquipos.getPrimero();
        while(aux != null){
            if(aux.getEquipo().getNombre().equalsIgnoreCase(nombre)){
                return aux.getEquipo();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public Jugador buscarJugador(int id){
        NodoEquipo auxEquipo = listaEquipos.getPrimero();
        while(auxEquipo != null){
            NodoJugador auxJugador = auxEquipo.getEquipo().getJugadores().getPrimero();
            while(auxJugador != null){
                if(auxJugador.getJugador().getId() == id){
                    return auxJugador.getJugador();
                }
                auxJugador = auxJugador.getSiguiente();
            }
            auxEquipo = auxEquipo.getSiguiente();
        }
        return null;
    }

    public Equipo buscarEquipoJugador(int id){
        NodoEquipo auxEquipo = listaEquipos.getPrimero();
        while(auxEquipo != null){
            NodoJugador auxJugador = auxEquipo.getEquipo().getJugadores().getPrimero();
            while(auxJugador != null){
                if(auxJugador.getJugador().getId() == id){
                    return auxEquipo.getEquipo();
                }
                auxJugador = auxJugador.getSiguiente();
            }
            auxEquipo = auxEquipo.getSiguiente();
        }
        return null;
    }

    public void cargarEquipos(String ruta){
        try{
            BufferedReader br = new BufferedReader(new FileReader(ruta));
            String linea;
            int importados = 0;
            int repetidos = 0;
            while((linea = br.readLine()) != null){
                String[] datos = linea.split(";");
                if(buscarEquipo(datos[0]) != null){
                    repetidos++;
                    continue;
                }
                Equipo equipo = new Equipo(datos[0], datos[1], datos[2]);
                listaEquipos.insertar(equipo);
                importados++;
            }
            br.close();
            JOptionPane.showMessageDialog(null, "Equipos importados correctamente.\n" +
                    "Importados: " + importados + "\nRepetidos ignorados: " + repetidos);
        } catch(IOException e){
            JOptionPane.showMessageDialog(null, "Error lectura de equipos.");
        }
    }

    public void cargarJugadores(String ruta){
        try{
            BufferedReader br = new BufferedReader(new FileReader(ruta));
            String linea;
            int importados = 0;
            int repetidos = 0;
            while((linea = br.readLine()) != null){
                String[] datos = linea.split(";");
                if(buscarJugador(Integer.parseInt(datos[3])) != null){
                    repetidos++;
                    continue;
                }
                Jugador jugador = new Jugador(datos[0], datos[1], Integer.parseInt(datos[2]), Integer.parseInt(datos[3]));
                Equipo equipo = buscarEquipo(datos[4]);
                if(equipo != null){
                    equipo.getJugadores().insertar(jugador);
                    importados++;
                }
            }
            JOptionPane.showMessageDialog(null, "Jugadores importados correctamente.\n" +
                    "Importados: " + importados + "\nRepetidos ignorados: " + repetidos);
            br.close();
        } catch (IOException e){
            JOptionPane.showMessageDialog(null, "Error lectura de jugadores.");
        }
    }
}
