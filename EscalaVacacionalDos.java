


public class EscalaVacacionalDos{
	int arrey[] = new int[] {10, 15, 15, 15, 20, 20, 25};
	int i = 0;
    
	public EscalaVacacionalDos(int i){
		this.i = i;
	}

	public EscalaVacacionalDos(){  }
	
	public void setEscalaVacacional(){
	   this.i = i;
	}
	
    public void muestraDiasVacaciones(){
	   for(int d = 0; d < arrey.length; d++){
	       System.out.println("\t------------------------------------------------------\n\t[ Estimado Empleado, sus vacaciones son de: " + arrey[d] + " dias! ]");
	   } 
    }
}