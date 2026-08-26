import java.util.*;
import java.lang.Thread.*;
import java.util.ArrayList;
import java.util.List;

public class DEMO {
    public static void main(String[] args) {
      load l = new load();
      Thread cp = new Thread(l);
      Thread tc = new Thread(l);
      Thread x = new Thread(l);
      
      cp.start();
      tc.start();
      x.start();
    }
}

class load implements Runnable{
    
    private int perc = 10;
    
    public load(){
        
    }
    
    
    @Override
    public void run(){
        try{
            int s = 0;
            for(int i = 0; i <= 10; i++){
                s = perc * i;
                System.out.print("\033[H\033[2J");
                System.out.println("\n\n \t \t Cargando archivos... [" + s + " % ]");
                Thread.sleep(200);
            }
            
            if(s == 100){
                System.out.println(" \n \n\t\t[ (✓) Tarea Finalizada! ]");
            }
            
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
