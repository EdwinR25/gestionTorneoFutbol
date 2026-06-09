import javax.naming.AuthenticationException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Resultado extends JFrame implements ActionListener {

    private JPanel pnlTitulo, pnlPartidos, pnlResultado, pnlBotones;
    private JLabel lblTitulo;
    private JButton btnGuardar, btnLimpiar, btnSalir;
    private JComboBox comboJornadas;
    private Container contenedor;
    private JTextField[] txtLocal, txtVisitante;

    private Liga liga;

    public Resultado(Liga liga){
        this.liga = liga;

        this.pnlTitulo = new JPanel(new GridLayout(2,1,5,5));
        this.lblTitulo = new JLabel("RESULTADOS", JLabel.CENTER);
        pnlTitulo.add(lblTitulo);

        this.pnlPartidos = new JPanel(new GridLayout(1,2,5,5 ));
        this.pnlResultado = new JPanel();
        this.comboJornadas = new JComboBox();
        cargarJornadas();
        if(comboJornadas.getItemCount() > 0){
            mostrarJornada();
        }
        pnlTitulo.add(comboJornadas);
        pnlPartidos.add(pnlResultado);

        this.pnlBotones = new JPanel(new GridLayout(1,3,5,5));
        this.btnGuardar = new JButton("Guardar");
        this.btnLimpiar = new JButton("Limpiar");
        this.btnSalir = new JButton("Salir");
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnLimpiar);
        pnlBotones.add(btnSalir);


        btnGuardar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnSalir.addActionListener(this);
        comboJornadas.addActionListener(this);

        this.contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(pnlTitulo, BorderLayout.NORTH);
        contenedor.add(pnlPartidos, BorderLayout.CENTER);
        contenedor.add(pnlBotones, BorderLayout.SOUTH);

        setTitle("Resultados");
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent evento){
        if(evento.getSource() == btnSalir){
            this.setVisible(false);
            this.dispose();
            Principal p2 = new Principal(liga);
            p2.setVisible(true);
        }
        if(evento.getSource() == btnLimpiar){
            limpiar();
        }
        if(evento.getSource() == comboJornadas){
            mostrarJornada();
        }
        if(evento.getSource() == btnGuardar){
            guardarMarcadores();
        }
    }

    public void limpiar(){
        for (int i = 0; i < txtLocal.length; i++) {
            txtLocal[i].setText("");
            txtVisitante[i].setText("");
        }
    }

    public void cargarJornadas(){
        NodoJornada aux = liga.getJornadas().getPrimero();
        while(aux != null){
            comboJornadas.addItem(aux.getJornada());
            aux = aux.getSiguiente();
        }
    }

    public void mostrarJornada(){
        pnlResultado.removeAll();
        Jornada jornada = (Jornada) comboJornadas.getSelectedItem();
        int cantidadPartidos = jornada.getPartidos().contar();
        NodoPartido aux = jornada.getPartidos().getPrimero();
        txtLocal = new JTextField[cantidadPartidos];
        txtVisitante = new JTextField[cantidadPartidos];
        if(jornada.getEquipoDescansa() == null){
            pnlResultado.setLayout(new GridLayout(cantidadPartidos,5,5,5));
        } else {
            pnlResultado.setLayout(new GridLayout(cantidadPartidos + 1,5,5,5));
        }
        int i = 0;
        while(aux != null){
            Partido partido = aux.getPartido();
            txtLocal[i] = new JTextField(2);
            txtVisitante[i] = new JTextField(2);
            pnlResultado.add(new JLabel(partido.getLocal().getNombre()));
            pnlResultado.add(txtLocal[i]);
            pnlResultado.add(new JLabel("-", JLabel.CENTER));
            pnlResultado.add(txtVisitante[i]);
            pnlResultado.add(new JLabel(partido.getVisitante().getNombre()));
            if(partido.isJugado()) {
                txtLocal[i].setText(String.valueOf(partido.getGolesLocal()));
                txtVisitante[i].setText(String.valueOf(partido.getGolesVisitante()));
            } else{
                txtLocal[i].setText("");
                txtVisitante[i].setText("");
            }
            i++;
            aux = aux.getSiguiente();
        }
        if(jornada.getEquipoDescansa() != null){
            pnlResultado.add(new JLabel(""));
            pnlResultado.add(new JLabel("Descansa:",JLabel.RIGHT));
            pnlResultado.add(new JLabel(jornada.getEquipoDescansa().getNombre(),JLabel.LEFT));
            pnlResultado.add(new JLabel(""));
            pnlResultado.add(new JLabel(""));
        }
        pnlResultado.revalidate();
        pnlResultado.repaint();

        int altura = 200 + (cantidadPartidos * 5);
        setSize(800, altura);
    }

    public void guardarMarcadores(){
        Jornada jornada = (Jornada) comboJornadas.getSelectedItem();
        NodoPartido aux = jornada.getPartidos().getPrimero();
        int i = 0;
        while(aux != null){
            try{
                int golesLocal = Integer.parseInt(txtLocal[i].getText().trim());
                int golesVisitante = Integer.parseInt(txtVisitante[i].getText().trim());
                if (golesLocal < 0 || golesVisitante < 0){
                    JOptionPane.showMessageDialog(null, "Los goles no pueden ser negativos.");
                    return;
                }
                Partido partido = aux.getPartido();
                partido.setGolesLocal(golesLocal);
                partido.setGolesVisitante(golesVisitante);
                partido.setJugado(true);
            } catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Los marcadores deben ser numéricos.");
                return;
            }
            aux = aux.getSiguiente();
            i++;
        }
        JOptionPane.showMessageDialog(null, "Resultados guardados correctamente.");
    }
}
