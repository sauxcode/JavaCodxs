//import java.util.Calendar;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Exceptions {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Calendar cal = Calendar.getInstance();
               //int hora = cal.get(Calendar.HOUR_OF_DAY);int minutos = cal.get(Calendar.MINUTE);int segundos = cal.get(Calendar.SECOND);
		try {
			System.out.print("\n Valor X: ");
			int X = sc.nextInt();
			System.out.println("\033[2J");
			System.out.print(" Valor Y: ");
			int Y = sc.nextInt();
			System.out.println("\033[2J");
			
	    	if(Y==0) {
				loopcount count = new loopcount();
				count.RL();
				System.out.println("\033[2J");
			}
			System.out.println(" Valor Z: " + X/Y);
		}
		catch (InputMismatchException e) {
		    System.out.println("\033[2J");
			System.out.println(" \n (!) ERROR \n---------------------------\n Ingrese un formato valido \n Valor Z (X / Y) = Error ");
		}
		catch (ArithmeticException e) {
			System.out.println(" (X) Imposible dividir entre cero!");
		}
		finally{
		    System.out.println();
			System.out.println("\n Fin del programa [|] ");//+ hora + ":" + minutos + ":" + segundos \n Hoy =>
			sc.close();
		}
	}
}

class loopcount {
	int loopshort = 10000;
	public loopcount() { }
	public void RL(){
	    do {
			System.out.println("888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888888");
			loopshort--;
		} while(loopshort != 0);
	}
}