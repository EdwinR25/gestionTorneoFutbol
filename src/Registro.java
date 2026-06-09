import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.lang.*;

public class Registro extends JFrame implements ActionListener {
    private JPanel pnlSeleccion, pnlFormulario, pnlEquipo, pnlJugador , pnlSalida;
    private JRadioButton radioEquipo, radioJugador;
    private ButtonGroup grupoSeleccion;
    private JLabel lblNombreEquipo, lblColorEquipo, lblEstadioEquipo;
    private JLabel lblNombreJugador, lblApellidoJugador, lblEdadJugador, lblIdJugador, lblEquipoJugador;
    private JTextField txtNombreEquipo, txtColorEquipo, txtEstadioEquipo;
    private JTextField txtNombreJugador, txtApellidoJugador, txtEdadJugador, txtIdJugador;
    private JComboBox comboEquipo;
    private JButton btnRegistrar, btnLimpiar, btnSalir;
    private Container contenedor;

    private Liga liga;

    public Registro(Liga liga){
        this.liga = liga;

        //Menú superior registro
        this.pnlSeleccion = new JPanel(new GridLayout(1,4));
        this.radioEquipo = new JRadioButton("Equipo");
        this.radioJugador = new JRadioButton("Jugador");
        this.grupoSeleccion = new ButtonGroup();
        grupoSeleccion.add(radioEquipo);
        grupoSeleccion.add(radioJugador);
        pnlSeleccion.add(new JLabel(""));
        pnlSeleccion.add(radioEquipo);
        pnlSeleccion.add(radioJugador);
        pnlSeleccion.add(new JLabel(""));

        //Menú central equipo
        this.pnlEquipo = new JPanel(new GridLayout(3,2,5,5));
        this.lblNombreEquipo = new JLabel("Nombre Equipo", JLabel.RIGHT);
        this.txtNombreEquipo = new JTextField(10);
        this.lblColorEquipo = new JLabel("Color Equipo", JLabel.RIGHT);
        this.txtColorEquipo = new JTextField(10);
        this.lblEstadioEquipo = new JLabel("Estadio Equipo", JLabel.RIGHT);
        this.txtEstadioEquipo = new JTextField(10);
        pnlEquipo.add(lblNombreEquipo);
        pnlEquipo.add(txtNombreEquipo);
        pnlEquipo.add(lblColorEquipo);
        pnlEquipo.add(txtColorEquipo);
        pnlEquipo.add(lblEstadioEquipo);
        pnlEquipo.add(txtEstadioEquipo);
        pnlEquipo.setVisible(false);

        //Menú central equipo
        this.pnlJugador = new JPanel(new GridLayout(5,2,2,2));
        this.lblNombreJugador = new JLabel("Nombre Jugador", JLabel.RIGHT);
        this.txtNombreJugador = new JTextField(10);
        this.lblApellidoJugador = new JLabel("Apellido Jugador", JLabel.RIGHT);
        this.txtApellidoJugador = new JTextField(10);
        this.lblEdadJugador = new JLabel("Edad Jugador", JLabel.RIGHT);
        this.txtEdadJugador = new JTextField(10);
        this.lblIdJugador = new JLabel("ID Jugador", JLabel.RIGHT);
        this.txtIdJugador = new JTextField(10);
        this.lblEquipoJugador = new JLabel("Equipo Jugador", JLabel.RIGHT);
        this.comboEquipo = new JComboBox<>();
        actualizarCombo();
        pnlJugador.add(lblNombreJugador);
        pnlJugador.add(txtNombreJugador);
        pnlJugador.add(lblApellidoJugador);
        pnlJugador.add(txtApellidoJugador);
        pnlJugador.add(lblEdadJugador);
        pnlJugador.add(txtEdadJugador);
        pnlJugador.add(lblIdJugador);
        pnlJugador.add(txtIdJugador);
        pnlJugador.add(lblEquipoJugador);
        pnlJugador.add(comboEquipo);
        pnlJugador.setVisible(false);

        //Menú central
        this.pnlFormulario = new JPanel(new CardLayout());
        pnlFormulario.add(pnlEquipo, "EQUIPO");
        pnlFormulario.add(pnlJugador, "JUGADOR");

        //Menú inferior botones
        this.pnlSalida = new JPanel(new GridLayout(1,3,2,2));
        this.btnRegistrar = new JButton("Registrar");
        this.btnLimpiar = new JButton("Limpiar");
        this.btnSalir = new JButton("Salir");
        pnlSalida.add(btnRegistrar);
        pnlSalida.add(btnLimpiar);
        pnlSalida.add(btnSalir);

        radioJugador.addActionListener(this);
        radioEquipo.addActionListener(this);
        btnRegistrar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnSalir.addActionListener(this);


        this.contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(pnlSeleccion, BorderLayout.NORTH);
        contenedor.add(pnlFormulario, BorderLayout.CENTER);
        contenedor.add(pnlSalida, BorderLayout.SOUTH);

        setTitle("Registro");
        setSize(400,100);
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent evento){
        CardLayout c1 = (CardLayout) pnlFormulario.getLayout();
        if(evento.getSource() == radioEquipo){
            c1.show(pnlFormulario, "EQUIPO");
            setSize(400,175);
        }
        if(evento.getSource() == radioJugador){
            c1.show(pnlFormulario, "JUGADOR");
            setSize(400,225);
        }
        if(evento.getSource() == btnRegistrar){
            if(radioEquipo.isSelected()){
                String nombreEquipo = txtNombreEquipo.getText().trim();
                String colorEquipo = txtColorEquipo.getText().trim();
                String estadioEquipo = txtEstadioEquipo.getText().trim();
                if(nombreEquipo.isEmpty() || colorEquipo.isEmpty() || estadioEquipo.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Debe llenar todos los campos para crear un equipo.");
                    return;
                } else {
                    Equipo equipo = new Equipo(nombreEquipo, colorEquipo, estadioEquipo);
                    if(validarRepetidos(equipo)){
                        JOptionPane.showMessageDialog(null, "Este equipo ya existe en la liga.");
                    } else{
                        liga.getEquipos().insertar(equipo);
                        actualizarCombo();
                        JOptionPane.showMessageDialog(null, "Equipo registrado correctamente.");
                        limpiar();
                    }
                }
            }
            if(radioJugador.isSelected()){
                String nombreJugador = txtNombreJugador.getText().trim();
                String apellidoJugador = txtApellidoJugador.getText().trim();
                String edadJugador = txtEdadJugador.getText().trim();
                String idJugador = txtIdJugador.getText().trim();
                if(nombreJugador.isEmpty() || apellidoJugador.isEmpty() || edadJugador.isEmpty() || idJugador.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Debe llenar todos los campos para crear un jugador.");
                    return;
                } else{
                    try{
                        int edad = Integer.parseInt(txtEdadJugador.getText());
                        int id = Integer.parseInt(txtIdJugador.getText());
                        Jugador jugador = new Jugador(nombreJugador,apellidoJugador,edad, id);
                        Equipo equipoSeleccionado = (Equipo) comboEquipo.getSelectedItem();
                        equipoSeleccionado.getJugadores().insertar(jugador);
                        JOptionPane.showMessageDialog(null, "Jugador registrado correctamente.");
                        limpiar();
                    } catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Edad e ID deben ser numéricos");
                        return;
                    }
                }
            }
        }
        if(evento.getSource() == btnLimpiar ){
            limpiar();
        }
        if(evento.getSource() == btnSalir ){
            this.setVisible(false);
            this.dispose();
            Principal p = new Principal(liga);
            p.setVisible(true);
        }

    }

    public void actualizarCombo(){
        comboEquipo.removeAllItems();
        NodoEquipo aux = liga.getEquipos().getPrimero();
        while(aux != null){
            comboEquipo.addItem(aux.getEquipo());
            aux = aux.getSiguiente();
        }
    }

    public boolean validarRepetidos(Equipo equipo){
        NodoEquipo aux = liga.getEquipos().getPrimero();
        while(aux != null){
            if(aux.getEquipo().getNombre().equalsIgnoreCase(equipo.getNombre())){
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public void limpiar(){
        txtNombreEquipo.setText("");
        txtColorEquipo.setText("");
        txtEstadioEquipo.setText("");
        txtNombreJugador.setText("");
        txtApellidoJugador.setText("");
        txtEdadJugador.setText("");
        txtIdJugador.setText("");
    }
}
