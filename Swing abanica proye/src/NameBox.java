import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NameBox extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField nombreField;
    private JTextField notaField;
    private JButton agregarBtn;

    public NameBox() {
        setTitle("Notas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columnNames = {"Nombre", "Nota"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());

        nombreField = new JTextField(15);
        notaField = new JTextField(5);
        agregarBtn = new JButton("Agregar");

        inputPanel.add(new JLabel("Nombre:"));
        inputPanel.add(nombreField);
        inputPanel.add(new JLabel("Nota:"));
        inputPanel.add(notaField);
        inputPanel.add(agregarBtn);

        add(inputPanel, BorderLayout.SOUTH);

        agregarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarFila();
            }
        });
    }
    private void agregarFila() {
        String nombre = nombreField.getText().trim();
        String notaStr = notaField.getText().trim();

        if (nombre.isEmpty() || notaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben estar llenos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int nota;
        try {
            nota = Integer.parseInt(notaStr);
            if (nota < 0 || nota > 100) {
                JOptionPane.showMessageDialog(this, "Nota fuera de rango!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La nota debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Object[] rowData = {nombre, nota};
        tableModel.addRow(rowData);

        nombreField.setText("");
        notaField.setText("");
        nombreField.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new NameBox().setVisible(true);
            }
        });
    }
}