import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Clasificacion extends JFrame implements ActionListener {

    private JPanel pnlTitulo, pnlTabla, pnlBotones;
    private JLabel lblTitulo;
    private JTable tabla;
    private JButton btnSalir;
    private Container contenedor;
    private Liga liga;

    private  String[] columnas = {
            "Equipo",
            "PJ",
            "PG",
            "PE",
            "PP",
            "Puntos"
    };

    public Clasificacion(Liga liga) {
        this.liga = liga;

        // Titulo
        pnlTitulo = new JPanel();
        lblTitulo = new JLabel("TABLA DE CLASIFICACIÓN");
        pnlTitulo.add(lblTitulo);

        //Tabla
        tabla = new JTable();
        pnlTabla = new JPanel();
        pnlTabla.add(new JScrollPane(tabla));
        cargarTabla();

        // Botones
        pnlBotones = new JPanel();
        btnSalir = new JButton("Salir");
        pnlBotones.add(btnSalir);

        btnSalir.addActionListener(this);

        // Contenedor
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(pnlTitulo, BorderLayout.NORTH);
        contenedor.add(pnlTabla, BorderLayout.CENTER);
        contenedor.add(pnlBotones, BorderLayout.SOUTH);

        setTitle("Clasificación");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSalir) {
            this.dispose();
            Principal p = new Principal(liga);
            p.setVisible(true);
        }
    }
    public void cargarTabla(){
        liga.calcularTabla();
        int cantidadEquipos =liga.getEquipos().contar();
        String[][] datos = new String[cantidadEquipos][6];
        NodoEquipo aux = liga.getEquipos().getPrimero();
        int fila = 0;
        while(aux != null){
            Equipo equipo = aux.getEquipo();

            datos[fila][0] = equipo.getNombre();
            datos[fila][1] = String.valueOf(equipo.getPartidosJugados());
            datos[fila][2] = String.valueOf(equipo.getVictorias());
            datos[fila][3] = String.valueOf(equipo.getEmpates());
            datos[fila][4] = String.valueOf(equipo.getDerrotas());
            datos[fila][5] = String.valueOf(equipo.getPuntos());

            fila++;
            aux = aux.getSiguiente();
        }
        tabla.setModel(new javax.swing.table.DefaultTableModel(datos,columnas));
    }
}
