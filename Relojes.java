import java.util.Scanner;
import static java.lang.Thread.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Relojes {
  
    static final String DB_URL = "jdbc:postgresql://ep-tiny-mouse-a426lqmn-pooler.us-east-1.aws.neon.tech/Elver%20Galarga%20%3A%29?sslmode=require&options=-c%20client_encoding%3DUTF8&targetServerType=primary";
    static final String USER = "neondb_owner";
    static final String PASS = "npg_5iAeDwvmMj8U";
    
    public static void main(String[] args) {
      
        try {
            // Cargar el driver (aunque opcional, ayuda a verificar el classpath)
            Class.forName("org.postgresql.Driver");
            System.out.println("[ Driver JDBC encontrado en el Classpath. ]");

        } catch (ClassNotFoundException e) {
            System.err.println("[ Error: Driver JDBC no encontrado. Revisa build.gradle. ]");
            return;
        }
      
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            
            System.out.println("¡Conexión exitosa!");
            
            String sql = "CREATE DATABASE IF NOT EXISTS Users"  + "ID INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY, " + "Nombre VARCHAR(255)" + ")";
            stmt.executeUpdate(sql);
            System.out.println("Base de datos creada exitosamente.");

        } catch (SQLException e) {
            System.err.println("Error de conexión a la base de datos:");
            e.printStackTrace();
        }
      
        Watch generic; generic = new Watch(); Watch samsung = new Watch(2022, "Samsung Galaxy Watch 5", 279.99, 'U', true); Watch casio = new Watch(2023, "Casio G-Shock ", 99.99, 'U', true); Watch appleWatch = new Watch(2024, "Apple iWatch Series 9", 399.99, 'U', true); Watch fitbit = new Watch(2023, "Fitbit Versa 4", 229.95, 'F', false);
        System.out.println("\033[2J");
        try{
            generic.Intro(); //casio.mostrarInfo(); appleWatch.mostrarInfo(); samsung.mostrarInfo();
            generic.ShowModified();
            sleep(1500); 
            System.out.println("\033[2J");
            generic.Intro(); casio.mostrarInfo(); appleWatch.mostrarInfo(); samsung.mostrarInfo(); fitbit.mostrarInfo(); generic.mostrarInfo();
            
        } catch(NumberFormatException e){
            System.out.println("\033[2J");
            System.out.println("\n \n \t (X) ERROR FORMAT \n---------------------------------------\n  La tabla no ha sido modificada! \n");
        } catch(Exception e){
            System.out.println("\033[2J");
            System.out.println("\n (X) Ha ocurrido un error inesperado! \n" );
        } 
    }
}

class Watch{
    int año;
    String modelo;
    double precio;
    char genero; // U: Unisex, M: Masculino, F: Femenino
    boolean gps;
    Scanner sc = new Scanner(System.in);
    int withGPS = 3;
    int total = 4; //3 relojes iniciales
    

    public Watch(int año, String modelo, double precio, char genero, boolean gps){
        this.año = año;
        this.modelo = modelo;
        this.precio = precio;
        this.genero = genero;
        this.gps = gps;
        if (gps) withGPS++;
    }
    public Watch(){ }

    public void ShowModified(){
        System.out.println("\n \t \t \t \t \t [(Z) iniciar] \t \t \n");
        char input = sc.nextLine().charAt(0);
        while(input != 'Z' && input != 'z' ){ 
            System.out.println("\033[2J");
            System.out.println("\n \t \t \t \t \t-------------------------------------------\n \t \t \t \t \t[ (X) Opción inválida, favor intente de nuevo! ]\n \n \t \t \t \t \t [ Press (Z) para continuar... ]  \n");    
            input = sc.nextLine().charAt(0);
        }   
        if(input == 'Z' || input == 'z'){         
            while(input == 'Z' || input == 'z'){ 
                System.out.println("\033[2J");
                try{
                    System.out.println("\n \t \t \t \t \t------------------------------\n \t \t \t \t \t[ (?) Que desea elegir ahora ]\n");
                    Thread.sleep(2000);
                    if(modelo == null && año == 0 && precio == 0.0 && genero == '\u0000'){
                        System.out.println("\n [(S) Agregar elment. y comparar] \t | \t [(E) Salir y ver datos iniciales] \t | \t [(Ram.Key) Reset.] \t | \t [(i) Info. Prog.] \n");
                    } else{
                        System.out.println("\n [(S) Cambiar valores de ult. elem.] \t | \t [(E) Salir y comparar] \t | \t [(Ram.Key) Reset.] \t | \t [(i) Info. Prog.]\n");
                    }
                    input = sc.nextLine().charAt(0);

                    System.out.print("\n \n \n \t \t \t \t \t  [ Recibiendo solicitud... ] \n");
                    Thread.sleep(0150);

                    if(input == 'S' || input == 's'){
                        if(total != 4) total--; //resta si ya se habia agregado un reloj
                        System.out.println("\033[2J");
                        System.out.println(" -> Agregando elementos al reloj...\n----------------------------------------------------\n");
                        System.out.print(" (?) Modelo del reloj: ");
                        modelo = sc.nextLine();
                        System.out.print(" (?) Año de lanzamiento: ");
                        año = Integer.parseInt(sc.nextLine());
                        System.out.print(" (?) Precio del reloj: $");
                        precio = Double.parseDouble(sc.nextLine());
                        System.out.print(" (?) Género (U: Unisex, M: Masculino, F: Femenino): \n \t \t");
                        genero = sc.nextLine().charAt(0);
                        System.out.print(" (?) ¿Tiene GPS? (S/N): ");
                        char gpsIn = sc.nextLine().charAt(0);
                        if(gpsIn == 'S' || gpsIn == 's'){ gps = true; withGPS++;} else gps = false; 
                        total++;
                        System.out.println("\033[2J");
                        System.out.println("\n \t \t \t \t \t  Espere, agregando ... \n");
                        Thread.sleep(4000);
                        
                    }
                    if(input == 'E' || input == 'e'){  
                        if(modelo == null && año == 0 && precio == 0.0 && genero == '\u0000'){
                            System.out.println("\033[2J");
                            System.out.println("\n \t \t \t \t \t---------------------------------------\n \t \t \t \t \t[ (X) La tabla no ha sido modificada! ]\n");
                            Thread.sleep(4000);
                        } else{
                            System.out.println("\033[2J");
                            System.out.println("\n \t \t \t \t \t Modificando tabla... \n");
                            Thread.sleep(3000);
                        }
                    } 
                    else if(input == 'i'){
                        System.out.println("\033[2J");
                        System.out.println("\n \t \t \t \t \t--------------------------------------\n \t \t \t \t \t[ (!) Version: \t \t \t 5.0 ]\n");
                        Thread.sleep(4000);
                        input = 'Z';
                    }
                    else{
                        input = 'Z';
                    }
                }catch(InterruptedException e){ }
            }
            sc.close();
        }
    }

    public double percentage(){//valores calculables
        return (withGPS / (double) total) * 100; 
    } 

    public void Intro(){
        System.out.println("     -----------------------------------------\t ( Watch Compare )\t-------------------------------------------------\n");
        System.out.println(" \t \t \t (Version: 5.0) \t \t | \t \t  Porcentaje relojes con GPS: " + percentage() + "% \n");
        System.out.println(" Nombre y modelo \t \t \t \t Año \t \t Precio \t \t Género \t GPS \n    ---------------------------------------------------------------------------------------------------------------------");
    }

    public void mostrarInfo(){
        if(modelo == null && año == 0 && precio == 0.0 && genero == '\u0000'){
            System.out.println("\n \t \t \t \t \t \t [ (1) Datos iniciales! ]\n");
            return;
        }
        if (modelo.length() >= 25) {
            modelo = modelo.substring(0, 7) + "...";
        } else if(modelo.length() < 19) modelo = String.format("%-25s", modelo);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------");
        System.out.println("[ " + modelo + " \t \t \t " + año + " \t \t  $" + precio + " \t \t  " + (genero == 'U' ? "Unisex" : (genero == 'M' ? "Masculino" : "Femenino")) + " \t " + (gps ? "Sí" : "No") + " ]"); 
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------");
    }
}


