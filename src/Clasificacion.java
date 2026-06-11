import javax.swing.*;
import javax.swing.table.TableColumnModel;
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
            "Puesto",
            "Equipo",
            "PJ",
            "PG",
            "PE",
            "PP",
            "GF",
            "GC",
            "DG",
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
        tabla.setRowHeight(25);
        tabla.setEnabled(false);
        cargarTabla();
        pnlTabla = new JPanel(new BorderLayout());
        pnlTabla.add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Botones
        pnlBotones = new JPanel();
        btnSalir = new JButton("Salir");
        pnlBotones.add(btnSalir);
        btnSalir.addActionListener(this);

        // Contenedor
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout(10, 10));
        contenedor.add(pnlTitulo, BorderLayout.NORTH);
        contenedor.add(pnlTabla, BorderLayout.CENTER);
        contenedor.add(pnlBotones, BorderLayout.SOUTH);

        setTitle("Clasificación");
        setSize(850, 400);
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
        Equipo[] equipos = new Equipo[cantidadEquipos];
        NodoEquipo aux = liga.getEquipos().getPrimero();
        int posicion = 0;
        while(aux != null){
            equipos[posicion] = aux.getEquipo();
            posicion++;
            aux = aux.getSiguiente();
        }

        //Ordenar por puntos y diferencia de gol

        for (int i = 0; i < cantidadEquipos - 1; i++) {
            for (int j = i + 1; j < cantidadEquipos; j++) {
                if(equipos[i].getPuntos() < equipos[j].getPuntos()){
                    Equipo temp = equipos[i];
                    equipos[i] = equipos[j];
                    equipos[j] = temp;
                } else if (equipos[i].getPuntos() == equipos[j].getPuntos() && equipos[i].getDiferenciaGol() < equipos[j].getDiferenciaGol()) {
                   Equipo temp = equipos[i];
                   equipos[i] = equipos[j];
                   equipos[j] = temp;

                }
            }
        }
        String[][] datos = new String[cantidadEquipos][10];
        for (int fila = 0; fila < cantidadEquipos; fila++) {
            Equipo equipo = equipos[fila];
            int pj = equipo.getVictorias() + equipo.getEmpates() + equipo.getDerrotas();
            int dg = equipo.getGolesFavor() - equipo.getGolesContra();

            datos[fila][0] = String.valueOf(fila + 1);
            datos[fila][1] = equipo.getNombre();
            datos[fila][2] = String.valueOf(pj);
            datos[fila][3] = String.valueOf(equipo.getVictorias());
            datos[fila][4] = String.valueOf(equipo.getEmpates());
            datos[fila][5] = String.valueOf(equipo.getDerrotas());
            datos[fila][6] = String.valueOf(equipo.getGolesFavor());
            datos[fila][7] = String.valueOf(equipo.getGolesContra());
            datos[fila][8] = String.valueOf(equipo.getDiferenciaGol());
            datos[fila][9] = String.valueOf(equipo.getPuntos());
        }
        tabla.setModel(new javax.swing.table.DefaultTableModel(datos, columnas));

        //Ancho de cada columna

        TableColumnModel modeloColumnas = tabla.getColumnModel();

        modeloColumnas.getColumn(0).setPreferredWidth(50);
        modeloColumnas.getColumn(1).setPreferredWidth(220);
        modeloColumnas.getColumn(2).setPreferredWidth(45);
        modeloColumnas.getColumn(3).setPreferredWidth(45);
        modeloColumnas.getColumn(4).setPreferredWidth(45);
        modeloColumnas.getColumn(5).setPreferredWidth(45);
        modeloColumnas.getColumn(6).setPreferredWidth(45);
        modeloColumnas.getColumn(7).setPreferredWidth(45);
        modeloColumnas.getColumn(8).setPreferredWidth(45);
        modeloColumnas.getColumn(9).setPreferredWidth(60);

    }
}
