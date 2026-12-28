package practica12;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Practica12 extends JFrame {

    public Practica12() {
        setTitle("Plano 3D");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        PlanoCartesiano planoCartesiano = new PlanoCartesiano();
        add(planoCartesiano, BorderLayout.CENTER);
        JPanel panelBotones = new JPanel(); // Contenedor
        JPanel izquierda = new JPanel(); // Panel de seleccion de figura
        JButton anterior = new JButton(">>");
        anterior.addActionListener(e -> { // Cambiar a metodos para modificar opcFigura e indiceMalla
            planoCartesiano.opcFigura = false;
            planoCartesiano.indiceMalla++;
            planoCartesiano.repaint();
        });
        JButton todos = new JButton("Todos");
        todos.addActionListener(e -> {
            planoCartesiano.opcFigura = true;
            planoCartesiano.indiceMalla = 0;
            planoCartesiano.repaint();
        });
        izquierda.add(anterior);
        izquierda.add(todos);
        panelBotones.add(izquierda, BorderLayout.WEST);
        /**
         * JPanel derecha = new JPanel(); // Panel de rotacion de figuras
         * JButton rX = new JButton("X");
         * JButton rY = new JButton("Y");
         * JButton rZ = new JButton("Z");
         * panelBotones.add(derecha, BorderLayout.EAST);
         */
        add(panelBotones, BorderLayout.SOUTH);
        setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new Practica12());
    }
}
