import java.util.Scanner;
import java.util.Random;

public class NumchoiceAwards2026 {
  public static void main (String args[]) {
 
    Numchoice n = new Numchoice();
    
  } 
}

class Numchoice{
	int numr = 0;
	char numd = 0;
    Scanner scan = new Scanner(System.in);
    
	public Numchoice(char numd){
		this.numd = numd;
	}

	public Numchoice(){  
	   Random rnx = new Random();
       int num = 8, mx = 5, mn = 1;
       numr = (int) rnx.nextInt(mx - mn + 1) + mn; //Math.random()* mx + mn; o (( int) ( Math.random () * 5 ) 1 ); asi nooo maetro!!
    
	   while(num != 0){ 
	        System.out.print("\n\n\t------------------------------------------------------\n\t Adivine, adivinador/a! \n \t (494 = Ayuda, 0 = Salir del Prog.) \n\t------------------------------------------------------\n\t Ingresar numero: ");
	        num = scan.nextInt();
	       
	        if(num == 494){
	           System.out.println("\033[2J");
	           System.out.println("\tCentro de ayuda\n------------------------------------------------------\n Para utilizar este programa, debe introducir un numero entero entre el 1 y el 5. \n Si el valor del argumento y el número aleatorio son iguales,\n se muestra el numero elegido por usted y el de la maquina, \n indicando que ha adivinado correctamente. De lo contrario, si son diferentes, \n aparecera el número aleatorio generado junto con el siguiente mensaje: \n “Lo sentimos, Ud. No ha adivinado el número, favor vuelva \n a intentarlo”. Si se introduce un número no válido (menor que 1 (Obviando el numero 0, \n que es salir) o mayor que 5), Se mostrara un mensaje en la pantalla \n indicandole al usuario similar a: \n Ud. ha introducido un número inválido.");
	           scan.nextLine();
	           scan.nextLine();
	           System.out.println("\033[2J");
	        }
	        else if(num >= 1 && num <= 5){
	           if(num == numr){
	             System.out.println("\033[2J");
	             System.out.println("\t--------------------------------\n\t[ Numero => usuario: " + num + ", CPU: " + numr + " ]");
	             num = 0;
	           }
	           else{
	               System.out.println("\033[2J");
	               System.out.println("\t-------------------------------------------------------------------------------------------------------------------------------\n\t[ ( X ) Los numeros no coinciden: Numero de maq. " + numr + ", “Lo sentimos, Ud. No ha adivinado el número, favor vuelva a intentarlo”. ]");
	               num = 0;
	           } 
	        }
	        else if(num == 0){
	               System.out.println("\033[2J");
	               System.out.println("\n\n\t\t Bye!");
	        }
	        else{
	              System.out.println("\033[2J");
	              System.out.println("\t-------------------------------------------------------------------------------------------------------------\n\t[ ( X ) Error de comando: " + num + ", “Lo sentimos, Ud. Introdujo un valor inexistente, favor vuelva a intentarlo”. ]");
	       }
	   }
	   scan.close();
	}
}