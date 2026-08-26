import java.util.*;
import java.lang.Thread.*;
import java.util.ArrayList;
import java.util.List;

public class DEMO {
    public static void main(String[] args) {
      SharedList list = new SharedList();
      Thread tp = new Thread(new Producer(list));
      Thread tc = new Thread(new Consumer(list));
      
      tp.start();
      tc.start();
  }
}

class SharedList{
    private List<Integer> list = new ArrayList<>();
    private final int Capcity = 5;
    
    public synchronized void Produce(int vlue) throws InterruptedException{
        while (list.size() == Capcity){
            wait();
        }
        list.add(vlue);
        System.out.println("[ Producido: " + vlue + " ]");
        notify();
    }
    
    public synchronized int Consume() throws InterruptedException{
        while (list.isEmpty()){
            wait();
        }
        int vlue = list.remove(0);
        System.out.println("[ Producido: " + vlue + " ]");
        notify();
        return vlue;
    }
}

class Producer implements Runnable{
  private SharedList list;
  
    public Producer(SharedList list){
      this.list = list;
    }
  
  @Override
  public void run(){
    
      System.out.print(" Data processing... \n");
      try{
        
        for(int i = 1; i <= 5; i++){
            Thread.sleep(1000);
            list.Produce(i);
            System.out.println("[ Consumir: " + i + " ]");
        }
      }
      catch(InterruptedException e){
        Thread.currentThread().interrupt();
      }
    
    System.out.println("\n\t [ (✓) Producido ]");
  }
}

class Consumer implements Runnable{
  private SharedList list;
  
    public Consumer(SharedList list){
      this.list = list;
    }
  
  @Override
  public void run(){
      try{
        
        for(int i = 1; i < 5; i++){
            Thread.sleep(1000);
            list.Consume();
        }
      }
      catch(InterruptedException e){
        Thread.currentThread().interrupt();
      }
    
    System.out.println("\n\t [ (✓) Consumido ]");
  }
}

