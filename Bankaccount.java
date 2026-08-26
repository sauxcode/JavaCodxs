
import java.util.Scanner;
import java.util.InputMismatchException;
import static java.lang.Thread.*;

//E 5 : 

class Bankaccount{
    Scanner sc = new Scanner(System.in);
    long  accountID = 0000001;
    int Balance = 0;
    /*
    public Bankaccount(long accountID, int Balance){
        this.accountID=accountID;
        this.Balance=Balance;
    }
    */
    public Bankaccount(){
        
    }
    
    public void addtobalance(int money){
        System.out.print("Ingrese cantidad a ingresar: ");
        money = sc.nextInt();
        
        Balance = Balance + money;
    }
    
    public void discountbalance(int money){
        
        System.out.print("Ingrese cantidad a retirar: ");
        money = sc.nextInt();
        System.out.println(" \n ");
        if(Balance > money){
            Balance = Balance - money;
            System.out.println(" [(✓) Operación exitosa. Su saldo actual es de: RD$" + Balance + "]");
        }
        else{
           ErrorExcept e = new ErrorExcept();
           e.error();
            
        }
    }
}

class ErrorExcept{
    public void error(){
        System.out.println("[(!) Usted no posee saldo suficiente, favor ingrese una cantidad válida]");
    }
}


public class BankCentre {
    public static void main(String[] args) {
        //Cont mic = new Cont("números");
        //mic.start(); 
        
        Bankaccount bc = new Bankaccount();
            //mic.join();
        try {
            bc.addtobalance(0);
            bc.discountbalance(0);
            sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        catch(InputMismatchException e){
            System.out.print("\n  [ (!) Message: Err gueso, y en que banco tu vas a sacar tremenda cantidad?! ]");
        }
    }
}