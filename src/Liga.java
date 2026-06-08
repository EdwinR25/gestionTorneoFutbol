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

    public void mostrarCalendario(){
        NodoJornada auxJornada =
                listaJornadas.getPrimero();
        while(auxJornada != null){
            Jornada jornada =
                    auxJornada.getJornada();
            System.out.println(
                    "\nJORNADA "
                            + jornada.getFecha()
            );
            NodoPartido auxPartido =
                    jornada.getPartidos()
                            .getPrimero();
            while(auxPartido != null){
                Partido partido =
                        auxPartido.getPartido();
                System.out.println(
                        partido.getLocal().getNombre()
                                + " vs "
                                + partido.getVisitante().getNombre()
                );
                auxPartido =
                        auxPartido.getSiguiente();
            }
            auxJornada =
                    auxJornada.getSiguiente();
        }
    }
}
