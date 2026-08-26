// Unidad 07. Ejercicio 07.
// Interfaz tipo "Explorador".

// Archivo: ExploradorSimple.java

import javax.swing.*;
import javax.swing.tree.*;

public class ExploradorSimple {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Explorador");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500,300);

        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Root");
        DefaultMutableTreeNode docs = new DefaultMutableTreeNode("Documentos");
        DefaultMutableTreeNode imgs = new DefaultMutableTreeNode("Imágenes");
        DefaultMutableTreeNode vids = new DefaultMutableTreeNode("Videos");
        root.add(docs); root.add(imgs); root.add(vids);

        JTree tree = new JTree(root);
        JTextArea area = new JTextArea();
        area.setEditable(false);

        tree.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (nodo != null) {
                area.setText("Seleccionaste: " + nodo.getUserObject().toString());
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(tree),
                new JScrollPane(area));
        split.setDividerLocation(150);

        frame.add(split);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
