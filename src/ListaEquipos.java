public class ListaEquipos {

    private NodoEquipo primero;

    public ListaEquipos(){
        primero = null;
    }

    public void insertar(Equipo equipo){

        NodoEquipo nuevo = new NodoEquipo(equipo);

        if(primero == null){
            primero = nuevo;
        }else{

            NodoEquipo aux = primero;

            while(aux.getSiguiente() != null){
                aux = aux.getSiguiente();
            }

            aux.setSiguiente(nuevo);
        }
    }
}