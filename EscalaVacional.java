

public class EscalaVacional{
	int arrey[] = new int[] {10, 15, 15, 15, 20, 20, 25};
	int i = 0;
    
	public EscalaVacional(int i){
		this.i = i;
	}

	public EscalaVacional(){  }
	
	public void setEscalaVacional(){
	   this.i = i;
	}
	
	public void muestraDiasVacaciones(int c){
	    if(c > arrey.length) System.out.println("\t------------------------------------------------------\n\t[ Estimado Empleado, sus vacaciones son de: " + arrey[6] + " dias! ]");
        else System.out.println("\t------------------------------------------------------\n\t[ Estimado Empleado, sus vacaciones son de: " + arrey[c] + " dias! ]");
    }
}