import java.util.*;
import java.lang.Thread.*;

public class DEMO {
    public static void main(String[] args) {
      Contrlled_Task tsky = new Contrlled_Task();
      Thread t = new Thread(tsky);
      t.start();
      
      System.out.println("Una tarea \n------------------------------\n");
      
      try{
        Thread.sleep(5000);
      }catch(InterruptedException e){
        e.printStackTrace();
      }
      
      tsky.stop();
  }
}

class Contrlled_Task implements Runnable{
  private volatile boolean executing = true;
  
  @Override
  public void run(){
    while(executing){
      System.out.print("\t Data processing... \n");
      try{
        Thread.sleep(1000);
      }
      catch(InterruptedException e){
        Thread.currentThread().interrupt();
      }
    }
    System.out.println("\n\t [ (✓) Hilo detenido ]");
  }
  
  public void stop(){
    executing = false;
  }
}