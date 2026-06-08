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

    public Clasificacion(Liga liga) {

        // Titulo
        pnlTitulo = new JPanel();
        lblTitulo = new JLabel("TABLA DE CLASIFICACIÓN");
        pnlTitulo.add(lblTitulo);

        // Columnas
        String[] columnas = {
                "Equipo",
                "PJ",
                "PG",
                "PE",
                "PP",
                "Puntos"
        };

        // Datos temporales
        String[][] datos = {
                {"Equipo 1", "3", "2", "1", "0", "7"},
                {"Equipo 2", "3", "1", "1", "1", "4"},
                {"Equipo 3", "3", "0", "0", "3", "0"}
        };

        tabla = new JTable(datos, columnas);
        pnlTabla = new JPanel();
        pnlTabla.add(new JScrollPane(tabla));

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
}
