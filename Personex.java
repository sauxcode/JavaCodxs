//import java.util.InputMismatchException;

public class Personex {
	public static void main(String[] args) {
        Persona p = new Persona(0,"José");
		p.infop();
	String err = " No es posible tener " + p.age + " años. ";

		try {
		    if(p.age > 120 || p.age <= 0){
			System.out.println("\033[2J");
			throw new InValidAgeException(err);
		    }
		}
		/*catch (InputMismatchException e) {
			System.out.println(" \n (!) ERROR \n---------------------------\n Ingrese un formato válido !\n---------------------------");
		} xsiaca */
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
        System.out.println(" [ Nombre: \t" + nme + "]\n  [ Años: \t" + age + "] " );
    }
}


class InValidAgeException extends Exception{
    public InValidAgeException(String message){
        super(message);
    }
}