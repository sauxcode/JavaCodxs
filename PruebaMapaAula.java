//import java.util.Scanner;
//import java.util.Random;

public class PruebaMapaAula {

	public static void main(String args[]) {
		// creando una instancia de MapaAula
		MapaAula cm = new MapaAula();
		// Asignando una butaca a un estudiante1
		cm.asignaButaca("Romery");

		// Asignando una butaca a un segundo estudiante
		cm.asignaButaca("Braulio");

		// Asignando una butaca a un tercer estudiante
		cm.asignaButaca("Claudia");

		// Asignando una butaca a un cuarto estudiante
		cm.asignaButaca("Amado");

		//Mostrando el mapa del aula
		cm.mostrarMapaAula();

		//Buscando la butaca de un estudiante
		cm.buscarButaca("Amado");
		
		cm.buscarButaca("Claudia");

		//Buscando la butaca de otro estudiante
		cm.buscarButaca("Ramon");


	} //fin del mo?=todo main
}//fin de la clase


