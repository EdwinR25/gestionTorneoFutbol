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

    private Liga liga;

    public Resultado(Liga liga){
        this.liga = liga;


        this.pnlTitulo = new JPanel(new GridLayout(2,1,5,5));
        this.lblTitulo = new JLabel("RESULTADOS", JLabel.CENTER);
        pnlTitulo.add(lblTitulo);

        this.pnlPartidos = new JPanel(new GridLayout(1,2,5,5 ));
        this.pnlResultado = new JPanel(new GridLayout(6,5,5,5));
        this.comboJornadas = new JComboBox();
        // ejemplo de marcador automático
        for (int i = 0; i < 5; i++) {
            pnlResultado.add(new JLabel("EquipoLocal"));
            pnlResultado.add(new JTextField(1));
            pnlResultado.add(new JLabel(" - ", JLabel.CENTER));
            pnlResultado.add(new JTextField(1));
            pnlResultado.add(new JLabel("EquipoVisitante"));
        }
        comboJornadas.addItem("fecha1");
        comboJornadas.addItem("fecha2");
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

        this.contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(pnlTitulo, BorderLayout.NORTH);
        contenedor.add(pnlPartidos, BorderLayout.CENTER);
        contenedor.add(pnlBotones, BorderLayout.SOUTH);

        setTitle("Resultados");
        setSize(400,300);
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
    }

    public void limpiar(){

    }
}
