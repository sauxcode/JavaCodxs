public class MapaAula{
    int f=3, c=4, F=0, C=0;
    private String[][] butaca;
    
    public MapaAula(){
        this.butaca = new String[f][c];
        for(F = 0; F < f; F++){
	        for(C = 0; C < c; C++){
	           butaca[F][C] = null;
	        }
        }
        System.out.println("---------------------------------------------------------- Fila | Asint");
    }
	
	public void asignaButaca(String estudiante){
	    boolean ab = false;
	    for(F = 0; F < f; F++){
	        for(C = 0; C < c; C++){
	            if(butaca[F][C]==null){
	                butaca[F][C] = estudiante;
	                ab = true;
	                System.out.println("> [" + estudiante + "\t Se asignó a la butaca situada en la posc.: [" + (F + 1) + "] | ["+ (C + 1) + "] <");
	                return;
	            }
	        }
	    }
	    System.out.print("[ (X) No disponible para: " + estudiante + "] ");
	}
	
	public void buscarButaca(String estudiante){
	    String cleaname = estudiante.trim().toLowerCase();
	    //boolean findo = false;
        for (F = 0; F < f; F++) {
            for (C = 0; C < c; C++) {
                
                String storname = butaca[F][C];
                if(storname != null){
                    String clean_storname = storname.trim().toLowerCase();
                    if(cleaname.equals(clean_storname)){
                        System.out.println("\n -> " + estudiante + " se encuentra en la Fila [" + (F + 1) + "], Asint. [" + (C + 1) + "]. <- ");
                     // findo = true;
                        return; 
                    }
                }
            }
        }
        System.out.println("\n[ (X) ⚠️ tención: " + estudiante + " no está en ninguna butaca. ]");
	}
	
	public void mostrarMapaAula(){
	    System.out.println("\n\t  --- 🗺️ Mapa del Aula  🗺️ -- \n------------------------------------------------------------------");
	    for(F = 0; F < f; F++){
	        for(C = 0; C < c; C++){
	            String estudiante = butaca[F][C];
	            if(estudiante!=null){
	                System.out.print(" [" + estudiante + "] \t");
	            }
	            else{
	                System.out.print(" [(!) vacío ] \t");
	            }
	        }
	        System.out.println();
	    }
	    System.out.println("------------------------------------------------------------------");
	}
}

/*
public class MapaAula {

    // 2. En la clase, declare la variable miembro butaca de tipo String [][].
    private String[][] butaca;

    // Constructor para inicializar la matriz (pasos 1 y 3).
    public MapaAula() {
        // 3. Inicializar el tamaño del arreglo butaca a [3][4].
        // Nota: En Java, String[3][4] tiene 3 filas (índices 0, 1, 2) y 4 columnas (índices 0, 1, 2, 3).
        butaca = new String[3][4];
        // Inicializar todas las butacas a null (se asume que Java hace esto por defecto,
        // pero se puede hacer explícitamente si se prefiere).
     

    // 5. Crear el método para asignar estudiantes a las butacas:
    // a. Cree un método con el nombre asignaButaca que acepte un String como argumento.
    // Este argumento contendrá el nombre del estudiante.
    public boolean asignaButaca(String nombreEstudiante) {
        // b. En el método asignaButaca, escribir el código para realizar las siguientes tareas:
        // c. Recorrer la matriz MapaAula para identificar la primera butaca vacía para asignar a un estudiante.
        // Puede utilizar la sentencia for anidado para este propósito. 
        
     
                    // e. Imprimir la posición de la butaca para el estudiante y salir del bucle for utilizando la sentencia break.
                    // Se imprime la posición de forma legible para el usuario (fila + 1 y columna + 1).
                    System.out.println("✅ Butaca asignada a " + nombreEstudiante + " en la Fila " + (fila + 1) + ", Asiento " + (col + 1) + ".");
                    
                    // Salir del bucle interno (col)
                    // Para salir de ambos bucles se requiere una etiqueta o una bandera/return.
                    // Usaremos 'return' para salir completamente del método si se asigna.
                    return true;
                }
            }
        }
        
        // Si el programa llega aquí, significa que no se encontró ninguna butaca vacía.
        if (!butacaAsignada) {
            System.out.println("❌ No hay butacas vacías para " + nombreEstudiante + ". El aula está llena.");
        }
        
        return butacaAsignada;
    }

    // 6. Crear otro método público con el nombre mostrarMapaAula sin argumentos.
   

    // 7. Crear el método para dado un nombre de estudiante buscar en que butaca se encuentra
 
}*/