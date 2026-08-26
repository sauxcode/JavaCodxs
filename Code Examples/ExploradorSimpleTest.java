// Unidad 07. UT 07.
// Interfaz tipo "Explorador".

// Archivo: ExploradorSimple.java

import static org.junit.jupiter.api.Assertions.*;
import javax.swing.tree.DefaultMutableTreeNode;
import org.junit.jupiter.api.Test;

public class ExploradorSimpleTest {

    @Test
    void testNodosPrincipales() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Root");
        DefaultMutableTreeNode docs = new DefaultMutableTreeNode("Documentos");
        root.add(docs);
        assertEquals("Documentos", ((DefaultMutableTreeNode) root.getChildAt(0)).getUserObject());
    }
}
