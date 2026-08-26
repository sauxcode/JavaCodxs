
class Cajero implements Runnable{
    private String nme;
    
    public Cajero(String nme){
        this.nme = nme;
    }
    
    @Override 
    public void run(){
        System.out.println("[ (✓) Hilo " + nme + " ha comenzado! ] \n");
        for(int i = 1; i <= 5; i++){
            System.out.println("\t [ " + nme + ": procesando transacción " + i + "] \n");
            try{
                Thread.sleep(100);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("[ (✓) Hilo " + nme + " ha terminado! ]");
    }
}

public class Main{
    public static void main(String[] args) throws InterruptedException{
        String groupnme = "Cajeros";
        ThreadGroup cg = new ThreadGroup(groupnme);
        
        Thread t1 = new Thread(cg, new Cajero("Cajero 1"));
        Thread t2 = new Thread(cg, new Cajero("Cajero 2"));
        Thread t3 = new Thread(cg, new Cajero("Cajero 3"));
        
        System.out.println("Hilos activos en el grupo " + groupnme + "(Prepando " + cg.activeCount() + " hilos)\n");
        t1.start();
        t2.start();
        t3.start();
        
        System.out.println("Hilos activos en el grupo " + groupnme + "(Durante: Ejecutando " + cg.activeCount() + " hilos)\n");
        t1.join();
        t2.join();
        t3.join();
        
        System.out.println("Hilos activos en el grupo " + groupnme + "(Despues de: Finalizando " + cg.activeCount() + " hilos)\n");
        
    }
}