/* INF-5150. Unidad 04. Ejercio 03. 
Serialización con java.io.Serializable */

import java.io.*;

public class SerializacionEjemplo {
    public static void main(String[] args) {
        Persona p = new Persona("Laura", 28);
        //Crea un flujo que guarda objetos en un archivo binario.
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("persona.dat"))) {
            //Escribe el objeto Persona en el archivo.
            oos.writeObject(p);
            System.out.println("Persona guardada correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("persona.dat"))) {
            //Lee el objeto guardado y lo convierte nuevamente en un objeto Java.
            Persona personaLeida = (Persona) ois.readObject();
            System.out.println("Persona leída: " + personaLeida);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

