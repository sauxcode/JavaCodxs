import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

public class DiscountCalc extends JFrame implements ActionListener {
    private JTextField montoConsumoField;
    private JRadioButton rb10, rb15, rb20;
    private ButtonGroup grupoPropinas;
    private JLabel totalLabel;
    private JButton calcularButton;

    private static final DecimalFormat df = new DecimalFormat("0.00");

    public DiscountCalc() {

        setTitle("Propina");
        setSize(300, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Margen entre componentes


        JLabel montoLabel = new JLabel("Monto consumo:");
        montoConsumoField = new JTextField("100", 10);
        rb10 = new JRadioButton("10%", true);
        rb15 = new JRadioButton("15%");
        rb20 = new JRadioButton("20%");
        grupoPropinas = new ButtonGroup();
        grupoPropinas.add(rb10);
        grupoPropinas.add(rb15);
        grupoPropinas.add(rb20);
        calcularButton = new JButton("Calcular");
        totalLabel = new JLabel("Total: 0.00");

        calcularButton.addActionListener(this);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        add(montoLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(montoConsumoField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(rb10, gbc);

        gbc.gridy = 2;
        add(rb15, gbc);

        gbc.gridy = 3;
        add(rb20, gbc);

        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(calcularButton, gbc);

        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        add(totalLabel, gbc);

        calcularTotal();

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calcularButton) {
            calcularTotal();
        }
    }

    private void calcularTotal() {
        try {
            double monto = Double.parseDouble(montoConsumoField.getText());
            double porcentaje = 0;

            if (rb10.isSelected()) {
                porcentaje = 0.10;
            } else if (rb15.isSelected()) {
                porcentaje = 0.15;
            } else if (rb20.isSelected()) {
                porcentaje = 0.20;
            }

            double total = monto * (1 + porcentaje);
            totalLabel.setText("Total: " + df.format(total));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, introduce un monto válido.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
            totalLabel.setText("Total: 0.00");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new DiscountCalc();
            }
        });
    }
}
