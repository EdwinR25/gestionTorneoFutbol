import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.lang.*;
public class Principal extends JFrame implements ActionListener{
    private JPanel pnlTitulo, pnlOpciones, pnlSalida;
    private JButton btnRegistro, btnConsulta, btnResultado, btnClasificacion;
    private JButton btnGenerar, btnImportar, btnSalir;
    private Container contenedor;

    private Liga liga;

    public Principal(Liga liga) {
        this.liga = liga;

        //definicion objetos panel del titulo
        this.pnlTitulo = new JPanel(new GridLayout(1,1,5,5));
        pnlTitulo.add(new JLabel("BETPLAY DIMAYOR", JLabel.CENTER));

        //definicion panel de objetos de las opciones
        this.pnlOpciones = new JPanel();
        this.pnlOpciones.setLayout(new GridLayout(2, 2, 5 , 5));
        //adicionar objetos al panel opciones
        this.btnRegistro = new JButton("Registro");
        this.btnConsulta = new JButton("Consulta");
        this.btnResultado = new JButton("Resultados");
        this.btnClasificacion = new JButton("Clasificación");
        pnlOpciones.add(btnRegistro);
        pnlOpciones.add(btnConsulta);
        pnlOpciones.add(btnResultado);
        pnlOpciones.add(btnClasificacion);

        //definicion panel de los botones
        this.pnlSalida = new JPanel();
        this.pnlSalida.setLayout(new GridLayout(1,3, 5, 5));
        this.btnGenerar = new JButton("Generar");
        this.btnImportar = new JButton("Importar");
        this.btnSalir = new JButton("Salir");
        pnlSalida.add(btnGenerar);
        pnlSalida.add(btnImportar);
        pnlSalida.add(btnSalir);

        // Asignación de las acciones a los botones
        btnRegistro.addActionListener(this);
        btnConsulta.addActionListener(this);
        btnResultado.addActionListener(this);
        btnClasificacion.addActionListener(this);
        btnGenerar.addActionListener(this);
        btnImportar.addActionListener(this);
        btnSalir.addActionListener(this);

        // el contenedor obtiene el frame donde ubica los objetos graficos
        this.contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout(5, 5));
        contenedor.add(pnlTitulo,BorderLayout.NORTH);
        contenedor.add(pnlOpciones,BorderLayout.CENTER);
        contenedor.add(pnlSalida,BorderLayout.SOUTH);

        //sentencias menejo de la ventana
        setTitle("LIGA DE FUTBOL");
        setSize(300,300);
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnRegistro){
            setVisible(false);
            this.dispose();
            new Registro(liga);
        }
        if(evento.getSource() == btnConsulta){
            if(liga.getEquipos().contar() < 1){
                JOptionPane.showMessageDialog(null,"Debe registrar al menos un equipo.");
                return;
            }
            setVisible(false);
            this.dispose();
            new Consulta(liga);
        }
        if(evento.getSource() == btnClasificacion){
            setVisible(false);
            this.dispose();
            new Clasificacion(liga);
        }
        if(evento.getSource() == btnResultado){
            if(liga.getJornadas().getPrimero() == null){
                JOptionPane.showMessageDialog(null, "Debe generar el calendario primero.");
                return;
            }
            setVisible(false);
            this.dispose();
            new Resultado(liga);
        }
        if(evento.getSource() == btnGenerar){
            if(liga.getEquipos().contar() < 2){
                JOptionPane.showMessageDialog(null, "Debe registrar al menos dos equipos.");
                return;
            }
            liga.generarCalendario();
            JOptionPane.showMessageDialog(null, "Calendario generado correctamente.");
        }
        if(evento.getSource() == btnImportar){
            liga.cargarEquipos("data\\equipos.txt");
            liga.cargarJugadores("data\\jugadores.txt");
        }
        if(evento.getSource() == btnSalir){
            System.exit(0);
        }
    }

}
