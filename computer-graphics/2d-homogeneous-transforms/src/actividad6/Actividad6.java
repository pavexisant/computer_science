package actividad6;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Actividad6 extends JFrame {

    public Actividad6() {
        setTitle("Ventana Principal");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panelBotones = new JPanel(new GridLayout(1, 4, 10, 10));

        JButton btn1 = new JButton("Inciso 2");
        JButton btn2 = new JButton("Inciso 4");
        JButton btn3 = new JButton("Inciso 5");
        JButton btn4 = new JButton("Inciso 6");

        panelBotones.add(btn1);
        panelBotones.add(btn2);
        panelBotones.add(btn3);
        panelBotones.add(btn4);

        add(panelBotones, BorderLayout.CENTER);

        btn1.addActionListener(e -> abrirNuevoPlano(2));
        btn2.addActionListener(e -> abrirNuevoPlano(4));
        btn3.addActionListener(e -> abrirNuevoPlano(5));
        btn4.addActionListener(e -> abrirNuevoPlano(6));

        setVisible(true);
    }

    private void abrirNuevoPlano(int opc) {
        JFrame ventanaPlano = new JFrame("Plano Cartesiano - Inciso (" + opc + ")");
        ventanaPlano.setSize(600, 600);
        ventanaPlano.setLocationRelativeTo(null);
        ventanaPlano.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ventanaPlano.add(new PlanoCartesiano(opc));

        ventanaPlano.setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new Actividad6());
    }
}
