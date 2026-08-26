/* INF-5150. Unidad 04. Ejercio 03. 
Serialización con java.io.Serializable */

import java.io.Serializable;

public class Persona implements Serializable {

	 //Implementa la interfaz Serializable para que los objetos puedan ser escritos a disco.
	private static final long serialVersionUID = -6700692791501338209L;
	private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    //Sobrescribe toString() para mostrar los datos al leerlos.
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad;
    }
}