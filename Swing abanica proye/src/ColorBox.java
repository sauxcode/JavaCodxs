import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorBox extends JFrame {
    private JComboBox<String> colorComboBox;
    private JPanel colorPanel;

    private final String ROJO = "Rojo";
    private final String VERDE = "Verde";
    private final String AZUL = "Azul";

    public ColorBox() {

        setTitle("Selector de color");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] colors = {ROJO, VERDE, AZUL};
        colorComboBox = new JComboBox<>(colors);
        colorComboBox.setSelectedItem(VERDE);

        colorComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarColorPanel();
            }
        });

        JPanel controlPanel = new JPanel();
        controlPanel.add(colorComboBox);
        add(controlPanel, BorderLayout.WEST);

        colorPanel = new JPanel();

        //colorPanel.setPreferredSize(new Dimension(50, 50));
        colorPanel.setPreferredSize(new Dimension(1070, 890));


        colorPanel.setBorder(BorderFactory.createLineBorder(Color.YELLOW));

        cambiarColorPanel();

        add(colorPanel, BorderLayout.EAST);//CENTER
    }

    private void cambiarColorPanel() {
        String selectedColor = (String) colorComboBox.getSelectedItem();

        if (selectedColor != null) {
            switch (selectedColor) {
                case ROJO:
                    colorPanel.setBackground(Color.RED);
                    break;
                case VERDE:
                    colorPanel.setBackground(Color.GREEN);
                    break;
                case AZUL:
                    colorPanel.setBackground(Color.BLUE);
                    break;
                default:
                    colorPanel.setBackground(Color.WHITE);
                    break;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ColorBox().setVisible(true);
            }
        });
    }
}
