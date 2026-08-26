import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;


public class Lista extends JFrame implements ActionListener {
    private JCheckBox chkPizza;
    private JCheckBox chkPasta;
    private JCheckBox chkEnsalada;
    private JButton btnResumen;
    private JTextArea txtResumen;

    public Lista() {
        setTitle("PedidosYa!");
        setSize(250, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        chkPizza = new JCheckBox("Pizza");
        chkPasta = new JCheckBox("Pasta");
        chkEnsalada = new JCheckBox("Ensalada");

        btnResumen = new JButton("Resumen");
        btnResumen.addActionListener(this);

        // 3. Crear el JTextArea
        txtResumen = new JTextArea(8, 20); // 8 filas, 20 columnas
        txtResumen.setEditable(false);

        add(chkPizza);
        add(chkPasta);
        add(chkEnsalada);
        add(btnResumen);
        // Usar JScrollPane para que el JTextArea tenga scroll si es necesario
        add(new JScrollPane(txtResumen));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnResumen) {
            mostrarResumen();
        }
    }

    private void mostrarResumen() {
        StringBuilder resumen = new StringBuilder("Seleccionaste:\n");
        List<String> seleccionados = new ArrayList<>();

        if (chkPizza.isSelected()) {
            seleccionados.add("- Pizza");
        }
        if (chkPasta.isSelected()) {
            seleccionados.add("- Pasta");
        }
        if (chkEnsalada.isSelected()) {
            seleccionados.add("- Ensalada");
        }

        if (seleccionados.isEmpty()) {
            resumen.append("Nadaaaa.");
        } else {
            for (String item : seleccionados) {
                resumen.append(item).append("\n");
            }
        }

        txtResumen.setText(resumen.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Lista();
            }
        });
    }
}
