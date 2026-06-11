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
    private JButton btnRegistrar, btnActualizar, btnLimpiar, btnBuscar, btnSalir;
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
        this.pnlEquipo = new JPanel(new GridLayout(3,2,2,2));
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

        //Menú central jugador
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
        this.pnlSalida = new JPanel(new GridLayout(2,3,2,2));
        this.btnRegistrar = new JButton("Registrar");
        this.btnLimpiar = new JButton("Limpiar");
        this.btnActualizar = new JButton("Actualizar");
        this.btnBuscar = new JButton("Buscar");
        this.btnSalir = new JButton("Salir");
        pnlSalida.add(btnRegistrar);
        pnlSalida.add(btnActualizar);
        pnlSalida.add(btnBuscar);
        pnlSalida.add(btnLimpiar);
        pnlSalida.add(new JLabel(""));
        pnlSalida.add(btnSalir);

        radioJugador.addActionListener(this);
        radioEquipo.addActionListener(this);
        btnRegistrar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnBuscar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnSalir.addActionListener(this);


        this.contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(pnlSeleccion, BorderLayout.NORTH);
        contenedor.add(pnlFormulario, BorderLayout.CENTER);
        contenedor.add(pnlSalida, BorderLayout.SOUTH);

        setTitle("Registro");
        setSize(400,120);
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent evento){
        CardLayout c1 = (CardLayout) pnlFormulario.getLayout();
        if(evento.getSource() == radioEquipo){
            c1.show(pnlFormulario, "EQUIPO");
            setSize(400,180);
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
        if(evento.getSource() == btnActualizar){
            if(radioEquipo.isSelected()){
                String nombreEquipo = txtNombreEquipo.getText().trim();
                String colorEquipo = txtColorEquipo.getText().trim();
                String estadioEquipo = txtEstadioEquipo.getText().trim();
                if(nombreEquipo.isEmpty() || colorEquipo.isEmpty() || estadioEquipo.isEmpty()){
                    JOptionPane.showMessageDialog(null, "No puede haber un campo vacío para actualizar al equipo.");
                    return;
                } else{
                    actualizarEquipo();
                }
            }
            if(radioJugador.isSelected()){
                String nombreJugador = txtNombreJugador.getText().trim();
                String apellidoJugador = txtApellidoJugador.getText().trim();
                String edadJugador = txtEdadJugador.getText().trim();
                String idJugador = txtIdJugador.getText().trim();
                if(nombreJugador.isEmpty() || apellidoJugador.isEmpty() || edadJugador.isEmpty() || idJugador.isEmpty()){
                    JOptionPane.showMessageDialog(null, "No puede haber un campo vacío para actualizar al jugador.");
                    return;
                } else{
                    try{
                        int id = Integer.parseInt(txtIdJugador.getText());
                        actualizarJugador();
                        limpiar();
                    } catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "El ID debe ser numérico.");
                        return;
                    }
                }
            }
        }
        if(evento.getSource() == btnBuscar){
            if(radioEquipo.isSelected()){
                String nombreEquipo = txtNombreEquipo.getText().trim();
                if(nombreEquipo.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Debe ingresar el nombre del equipo que desea buscar.");
                    return;
                } else{
                    String nombre = txtNombreEquipo.getText();
                    Equipo equipo = liga.buscarEquipo(nombre);
                    if(equipo == null){
                        JOptionPane.showMessageDialog(null, "Equipo no encontrado.");
                    } else{
                        txtNombreEquipo.setText(equipo.getNombre());
                        txtColorEquipo.setText(equipo.getColor());
                        txtEstadioEquipo.setText(equipo.getEstadio());
                    }
                }
            }
            if(radioJugador.isSelected()){
                String idJugador = txtIdJugador.getText().trim();
                if(idJugador.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Debe ingresar el id del jugador que desea buscar.");
                    return;
                } else{
                    try{
                        int id = Integer.parseInt(txtIdJugador.getText());
                        Jugador jugador = liga.buscarJugador(id);
                        if(jugador == null){
                            JOptionPane.showMessageDialog(null, "Jugador no encontrado.");
                        } else{
                            Equipo equipo = liga.buscarEquipoJugador(id);
                            txtNombreJugador.setText(jugador.getNombre());
                            txtApellidoJugador.setText(jugador.getApellido());
                            txtIdJugador.setText(String.valueOf(jugador.getId()));
                            txtEdadJugador.setText(String.valueOf(jugador.getEdad()));
                            comboEquipo.setSelectedItem(equipo);
                        }
                    } catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "El ID debe ser numérico.");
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

    public void actualizarEquipo(){
        String nombre = txtNombreEquipo.getText();
        Equipo equipo = liga.buscarEquipo(nombre);
        if(equipo == null){
            JOptionPane.showMessageDialog(null, "El equipo no existe.");
            return;
        }
        equipo.setColor(txtColorEquipo.getText());
        equipo.setEstadio(txtEstadioEquipo.getText());
        JOptionPane.showMessageDialog(null,"Equipo Actualizado.");
    }

    public void actualizarJugador(){
        int id = Integer.parseInt(txtIdJugador.getText());
        Jugador jugador = liga.buscarJugador(id);
        if(jugador == null){
            JOptionPane.showMessageDialog(null, "El jugador no existe.");
            return;
        }
        try{
            int edad = Integer.parseInt(txtEdadJugador.getText());
            jugador.setNombre(txtNombreJugador.getText());
            jugador.setApellido(txtApellidoJugador.getText());
            jugador.setEdad(edad);
            JOptionPane.showMessageDialog(null, "Jugador actualizado.");
        } catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "La edad debe ser numérica.");
        }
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
