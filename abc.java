import java.util.Scanner;

public class abc{
    public static void main(String[] args){
        Scanner ch = new Scanner(System.in);
        boolean Ext = false;
        
        while (!Ext) {
            String word = "?";
            try {
                System.out.println("Ingrese una cadena: ");
                word = ch.nextLine();
                if (word.equals("salir")) { 
                    System.out.print("\n " + Ext);
                    Ext = true;
                    System.out.println(" -| " + Ext);
                }
                else{
                    int num = Integer.parseInt(word);
                    System.out.println("Número: " + num);
                }
                Thread.sleep(2000);
            } catch (NumberFormatException e) {
                System.out.println(" (X) Formato inválido");
            } catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        ch.close();
    }
}