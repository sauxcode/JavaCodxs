import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FromUpToDown extends JFrame implements ActionListener {
    private JLabel contadorLabel;
    private JButton btnIncrementar;
    private JButton btnDecrementar;
    private int contador = 0;

    public FromUpToDown() {
        setTitle("Un Contador Más");
        setSize(300, 180);//250150
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//
        setLayout(new BorderLayout());

        contadorLabel = new JLabel(String.valueOf(contador), SwingConstants.CENTER);
        contadorLabel.setFont(new Font("Times New Roman", Font.CENTER_BASELINE, 450));//Arial

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout());


        btnIncrementar = new JButton("+");
        btnIncrementar.addActionListener(this);

        btnDecrementar = new JButton("-");
        btnDecrementar.addActionListener(this);

        panelBotones.add(btnDecrementar);
        panelBotones.add(btnIncrementar);


        add(contadorLabel, BorderLayout.CENTER);

        add(panelBotones, BorderLayout.SOUTH);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnIncrementar) {
            contador++;
            actualizarLabel();
        } else if (e.getSource() == btnDecrementar) {

            if (contador > 0) {
                contador--;
                actualizarLabel();
            } else {
                JOptionPane.showMessageDialog(this,
                        "límite mínimo del contador.",
                        "Advertencia",
                        JOptionPane.INFORMATION_MESSAGE);//WARNING_MESSAGE
            }
        }
    }

    private void actualizarLabel() {
        contadorLabel.setText(String.valueOf(contador));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FromUpToDown();
            }
        });
    }
}
