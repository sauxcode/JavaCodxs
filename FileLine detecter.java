//Desde aquí

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

public class Main{
    public static void main(String[] args){
        String namefile = "Hola.txt";
        try{
            File arc = new File(namefile);
            Scanner scn = new Scanner(arc);
            while(scn.hasNextLine()){
               String linesig = scn.nextLine();
               System.out.println(linesig);
            }
            scn.close();
        }catch(FileNotFoundException e){
            System.out.println(" [ (X) El archivo no existe ]");
            
        }catch(IOException e){
            System.out.println(" [ (X) Error de BIOS en el archivo " + e + " ]");
            e.printStackTrace();
        }
    }
}

