import java.util.Calendar;

import java.util.Scanner;

import java.time.LocalDate;//Time LocalDateTime tme = LocalDateTime.now();
import java.time.temporal.ChronoUnit;

public class Main {
	public static void main(String[] args) {
		int i = 1;
		Scanner x = new Scanner(System.in);
		
		System.out.print("\t Fechas\n-------------------------------------------------------\n Ingrese fecha (" + i + "): \n Dia: ");
		int d = x.nextInt();

		System.out.print("\n Mes: ");
		int m = x.nextInt();

		System.out.print("\n Año: ");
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
		
		System.out.print("\n Año: ");
		y = x.nextInt();
		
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
						System.out.println(" son diferentes, siendo año de fecha 1 mas reciente. ");
					}
					else {
						System.out.println(" son diferentes, siendo año de fecha 2 mas reciente. ");
					}
					
					if(z>= 1000 && z<=5040) {
						LocalDate f1 = LocalDate.of(z,t,u);
						LocalDate f2 = LocalDate.of(y,m,d);
						
						long days = ChronoUnit.DAYS.between(f1,f2);
						
						double years = days / 365.25, mont = days /30.44;
						
						System.out.println(" [ La diferencia de dias: " + days + ", meses: " + mont + " años: " + years + "] \n");//
						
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