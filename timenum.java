//import java.util.Calendar;
//import java.util.Scanner;
//import java.util.InputMismatchException;
import static java.lang.Thread.*;

/*
public class Main {
	public static void main(String[] args) {
		int i = 1;
		Scanner x = new Scanner(System.in);

		System.out.print("\t Fechas\n-------------------------------------------------------\n Ingrese fecha (" + i + "): \n Dia: ");
		int d = x.nextInt();

		System.out.print("\n Mes: ");
		int m = x.nextInt();

		System.out.print("\n AC1o: ");
		int y = x.nextInt();

		i++;

		int u = d;

		int t = m;

		int z = y;

		System.out.println("\033[2J");
		System.out.print("\t Fechas\n-------------------------------------------------------\n Ingrese fecha (" + i + "): \n Dia: ");
		d = x.nextInt();

		System.out.print("\n Mes: ");
		m = x.nextInt();

		System.out.print("\n AC1o: ");
		y = x.nextInt();

		if(m == 4 || t == 4 && m == 6 || t == 6 && m == 9 || t == 9 && m == 11 || t == 11){
		   if(d > 30 || u > 30) m = 0;
		}
		else if(m == 2 || t == 2){
		    if(d > 27 || u > 27) m = 0;
		}

		System.out.println("\033[2J");
		if(d >= 1 && d <=31) {
			if(m >= 1 && m <= 12) {
				if(y>= 1000 && y<=5040) {
					System.out.print("\t Fechas \n-------------------------------------------------------\n Las fechas");

					if(y == z) {
						if(m == t) {
							if(d == u) {
								System.out.println(" son exactamente iguales. ");
							}
							else if(d < u) {
								System.out.println(" son descendentes. ");
							}
							else {
								System.out.println(" son ascendentes.");
							}
						}
						else if(m < t) {
							System.out.println(" son diferentes, siendo fecha 1 mas reciente. ");
						}
						else {
							System.out.println(" son diferentes, siendo fecha 2 mas reciente. ");
						}
					}
					else if(y < z) {
						System.out.println(" son diferentes, siendo aC1o de fecha 1 mas reciente. ");
					}
					else {
						System.out.println(" son diferentes, siendo aC1o de fecha 2 mas reciente. ");
					}

					if(z>= 1000 && z<=5040) {
						LocalDate f1 = LocalDate.of(z,t,u);
						LocalDate f2 = LocalDate.of(y,m,d);

						long days = ChronoUnit.DAYS.between(f1,f2);

						double years = days / 365.25, mont = days /30.44;

						System.out.println(" [ La diferencia de dias: " + days + ", meses: " + mont + " aC1os: " + years + "] \n");//

						System.out.println(" Fecha 1: [" + u + "/" + t + "/" + z + "] & Fecha 2: [" + d + "/" + m + "/" + y + "]");
						System.out.println("\n-------------------------------------------------------");
					}
				}
				else {
					err();
				}
				if(t > 12) t = 0;
			}
			else {
				err();
			}
			if(u > 31) u = 0;
		}
		else {
			err();
		}
	}

	public static void err() {
		System.out.println("\033[2J");
		System.out.println("----------------------------\n| (X) Value not available! |\n----------------------------");
	}
}
*/

/*

Calendar calendario = Calendar.getInstance();
        int hora = calendario.get(Calendar.HOUR_OF_DAY);
        int minutos = calendario.get(Calendar.MINUTE);
        int segundos = calendario.get(Calendar.SECOND);
        System.out.println("Hora: " + hora + ":" + minutos + ":" + segundos);
*/

/*
class meo{
    int num;
    char chas;
    String set;

    public meo(String set, char chas, int num){
        this.set=set;
        this.chas=chas;
        this.num=num;
    }

    public meo(){

    }
}*/
/*
public class Exceptions {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        //Calendar cal = Calendar.getInstance(); int hora = cal.get(Calendar.HOUR_OF_DAY);int minutos = cal.get(Calendar.MINUTE);int segundos = cal.get(Calendar.SECOND);
		try {
			System.out.print("\n Valor X: ");
			int X = sc.nextInt();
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
			System.out.println(" \n (!) ERROR \n---------------------------\n Ingrese un formato vC!lido \n Valor Z (X / Y) = Error ");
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
}*/

/*
public class Personex {
	public static void main(String[] args) {
        Persona p = new Persona(0,"JosC)");
		p.infop();
		 String err = " No es posible tener " + p.age + " aC1os. ";

		try {
		    if(p.age > 120 || p.age <= 0){
			    System.out.println("\033[2J");
			    throw new InValidAgeException(err);
			}
		}*/
/*catch (InputMismatchException e) {
	System.out.println(" \n (!) ERROR \n---------------------------\n Ingrese un formato vC!lido !\n---------------------------");
} xsiaca *//*
catch (InValidAgeException e){
    System.out.println(" (!) Custom error \n---------------------------\n "+ err +" \n---------------------------");
}
}
}

class Persona{
int age = 1;
String nme = "Eduarda";

public Persona(int a, String nm){
 age = a;
 nme = nm;
}

public Persona(){ }

public void infop(){
 System.out.println(" [ Nombre: \t" + nme + "]\n  [ AC1os: \t" + age + "] " );
}
}


class InValidAgeException extends Exception{
public InValidAgeException(String message){
 super(message);
}
}*/

public class timenum {

	public static void main(String[] args) {

		try {
			System.out.println("Contando:");
			int f = 20;
			for(int i = 0; i < f; i++) {
				System.out.println(i + 1);
				sleep(2000);
			}
		}
		catch(InterruptedException e){ }

	}
}