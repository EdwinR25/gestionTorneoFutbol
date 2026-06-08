import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Consulta extends JFrame implements ActionListener {

    private JPanel pnlTitulo, pnlSuperior, pnlCentro, pnlBotones;
    private JLabel lblTitulo, lblEquipo;
    private JComboBox<String> comboEquipos;
    private JTextArea txtInfo;
    private JButton btnBuscar, btnLimpiar, btnSalir;
    private Container contenedor;
    private Liga liga;

    public Consulta(Liga liga) {
        // Título
        pnlTitulo = new JPanel();
        lblTitulo = new JLabel("CONSULTA DE EQUIPOS");
        pnlTitulo.add(lblTitulo);

        //Menú superior
        pnlSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        lblEquipo = new JLabel("Equipo:");
        comboEquipos = new JComboBox<>();
        comboEquipos.addItem("Equipo 1");
        comboEquipos.addItem("Equipo 2");

        btnBuscar = new JButton("Buscar");
        pnlSuperior.add(lblEquipo);
        pnlSuperior.add(comboEquipos);
        pnlSuperior.add(btnBuscar);

        // Menú central
        pnlCentro = new JPanel(new BorderLayout());
        txtInfo = new JTextArea();
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtInfo.setMargin(new Insets(10, 10, 10, 10));

        pnlCentro.add(new JScrollPane(txtInfo), BorderLayout.CENTER);

        // Menú inferior Botones
        pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnLimpiar = new JButton("Limpiar");
        btnSalir = new JButton("Salir");
        pnlBotones.add(btnLimpiar);
        pnlBotones.add(btnSalir);

        // Eventos
        btnBuscar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnSalir.addActionListener(this);

        // Contenedor
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout(10, 10));

        contenedor.add(pnlTitulo, BorderLayout.NORTH);
        contenedor.add(pnlSuperior, BorderLayout.PAGE_START);
        contenedor.add(pnlCentro, BorderLayout.CENTER);
        contenedor.add(pnlBotones, BorderLayout.SOUTH);

        // Ventanas
        setTitle("Consulta de Equipos");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBuscar) {
            String equipo = comboEquipos.getSelectedItem().toString();
            if (equipo.equals("Equipo 1")) {
            }
            if (equipo.equals("Equipo 2")) {
            }
        }
        if (e.getSource() == btnLimpiar) {
            txtInfo.setText("");
            comboEquipos.setSelectedIndex(0);
        }
        if (e.getSource() == btnSalir) {
            this.dispose();
            new Principal(liga);
        }
    }
}