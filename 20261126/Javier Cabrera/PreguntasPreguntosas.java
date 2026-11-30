/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package preguntaspreguntosas;
import java.util.Scanner;
/**
 *
 * @author jncr5
 */
public class PreguntasPreguntosas {

    
    public static void main(String[] args) {
        
        String resposta = primeraPregunta();
        int punts = respostaPrimera(resposta);

        System.out.println("Puntos obtenidos: " + punts);    
        

        
    }
    
    public static String primeraPregunta(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Primera pregunta: De estos nombres, cual es el de un animal real?(solo pon la letra)");
        System.out.println("A) Khezu");
        System.out.println("B) Anjanath");
        System.out.println("C) Pyukumuku");
        System.out.println("D) Minmi");
        
        String resposta = sc.nextLine();

        return resposta.toUpperCase();
    }
    public static int respostaPrimera(String resposta){
       switch (resposta) {
            case "A":
                System.out.println("Nop, el Khezu es un monstruo de la saga de videojuegos Monster Hunter. Buscalo si tienes curiosidad.");
                return 0;
            case "B":
                System.out.println("Nop, esto es un monstruo de la saga de Monster Hunter que parece un t-rex. Buscalo si tienes curiosidad.");
                return 0;
            case "C":
                System.out.println("Nop, esto es un pokemon con un nombre que me hacia mucha gracia. Buscalo si tienes curiosidad.");
                return 0;
            case "D":
                System.out.println("ENCERTASTE! Esto es un dinosaurio de la familia de los anquilosaurios con el nombre mas fiero de todos.");
                return 1;
            default:
                System.out.println("Eso no vale. Solo acepto A, B, C y D");
                return 0;
        } 
    }
    
}
