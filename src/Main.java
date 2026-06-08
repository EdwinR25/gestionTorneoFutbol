//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Equipo e1 = new Equipo("Nacional","Verde","Atanasio");
        Equipo e2 = new Equipo("Millonarios","Azul","Campín");
        Equipo e3 = new Equipo("America","Rojo","Pascual");

        Liga liga = new Liga();
        liga.getEquipos().insertar(e1);
        liga.getEquipos().insertar(e2);
        liga.getEquipos().insertar(e3);

        Principal principal = new Principal(liga);
        principal.setVisible(true);
    }
}