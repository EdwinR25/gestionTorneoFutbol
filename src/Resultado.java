import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Resultado extends JFrame implements ActionListener {

    private ArrayList<Partido> partidos;

    private JPanel pnlTitulo, pnlPartidos, pnlBotones;
    private JLabel lblTitulo;
    private JButton btnGuardar, btnLimpiar, btnSalir;
    private JComboBox comboJornadas;
    private Container contenedor;

    public void Resultado(){
        this.pnlTitulo = new JPanel();
        this.lblTitulo = new JLabel("RESULTADOS");
        pnlTitulo.add(lblTitulo);

        this.pnlPartidos = new JPanel(new GridLayout(partidos.size() + 1,1,5,5 ));

    }

    public void actionPerformed(ActionEvent evento){

    }
}
