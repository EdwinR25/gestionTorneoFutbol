import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Consulta extends JFrame implements ActionListener {

    private JPanel pnlTitulo, pnlSuperior, pnlCentro, pnlBotones;
    private JLabel lblTitulo, lblEquipo;
    private JComboBox<Equipo> comboEquipos;
    private JTextArea txtInfo;
    private JButton btnBuscar, btnLimpiar, btnSalir;
    private Container contenedor;
    private Liga liga;

    public Consulta(Liga liga) {
        this.liga = liga;

        // Título
        pnlTitulo = new JPanel();
        lblTitulo = new JLabel("CONSULTA DE EQUIPOS");
        pnlTitulo.add(lblTitulo);

        //Menú superior
        pnlSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        lblEquipo = new JLabel("Equipo:");
        comboEquipos = new JComboBox<>();
        cargarEquipos();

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
            mostrarEquipo();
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

    public void cargarEquipos(){
        NodoEquipo aux = liga.getEquipos().getPrimero();
        while(aux !=null){
            comboEquipos.addItem(aux.getEquipo());
            aux = aux.getSiguiente();
        }
    }

    public void mostrarEquipo(){
        Equipo equipo = (Equipo) comboEquipos.getSelectedItem();
        if(equipo == null){
            return;
        }

        txtInfo.setText("Equipo: " + equipo.getNombre() + "\nColor: " + equipo.getColor() + "\nEstadio: " + equipo.getEstadio() + "\n\nJUGADORES:\n ");
        NodoJugador aux = equipo.getJugadores().getPrimero();
        int contador = 1;
        while(aux !=null){
            Jugador jugador = aux.getJugador();
            txtInfo.append("\n" + contador +". " + jugador.getNombre() + " " + jugador.getApellido() + " Edad: " + jugador.getEdad() + " ID: " + jugador.getId());
            contador++;
            aux = aux.getSiguiente();
        }

    }
}