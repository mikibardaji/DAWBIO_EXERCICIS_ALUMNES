/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package culturageneral;

import java.util.Scanner;

/**
 *
 * @author iviss
 */
public class CulturaGeneral {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       String respuesta = PrimeraPregunta();
       int aciertos = PrimeraRespuesta(respuesta);
        System.out.println(" Puntuacion " + aciertos);
        
    }
    
public static String PrimeraPregunta() {
Scanner sc = new Scanner(System.in);

    System.out.println("¿Cuántos Horrocruxes existen en Harry Potter?");
    System.out.println("A. seis ");
    System.out.println("B. tres ");
    System.out.println("C. diez");
    System.out.println("D. siete");
    String respuesta = sc.nextLine();
    
    return respuesta;
}
    public static int PrimeraRespuesta (String respuesta){
      switch(respuesta){
          case "siete": 
              System.out.println("Acertaste. 50 puntos para Griffindor!!!");
              return 1;
              
          case "tres":
              System.out.println("Necesitas volver a Hogwarts");
              return 0;
              
          case "seis":
              System.out.println("te falta un horrocrux");
              return 0; 
             
          case "diez":
              System.out.println("Necesitas tutoria con Snape");
              return 0;
              
          default :
              System.out.println("Introduce una opcio valida  ");
              return 0;
      }
    }
}



      
    

