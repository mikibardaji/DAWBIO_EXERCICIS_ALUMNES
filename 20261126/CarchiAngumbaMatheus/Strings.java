/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package strings;

/**
 *
 * @author mca3765
 */
public class Strings {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String frase1="Hola que tal estas";
        String frase2="hola que tal estas";
        
        //equalsIgnoreCase
        if (frase1.equalsIgnoreCase(frase2)){
            System.out.println("Son iguales");
        } else {
            System.out.println("Son diferentes");
        }
        
        //equal
        if (frase1.equals(frase2)){
            System.out.println("Son iguales");
        } else {
            System.out.println("Son diferentes");
        }
        
        //Contains
        String frase3 = "estas";
        
        if (frase1.contains(frase3)){
        // case sensitive
            System.out.println("Sí contiene frase3");
        } else {
            System.out.println("No contiene frase3");
        }
        
        //endsWith
        if (frase1.endsWith(frase3)){
            System.out.println("Frase1 termina con " + frase3);
        } else {
            System.out.println("Frase1 NO termina con " + frase3);
        }
        
        //legth
        frase1="       Hola que tal        ";
        
        System.out.println("frase1 tiene " + frase1.length()+" carácteres");
        //cuentan los espacios
        
        //trim
        frase1=frase1.trim();
        //le quita los espacios en blanco
        System.out.println(frase1);
        System.out.println("frase1 tiene " + frase1.length()+" carácteres");

    }
    
}
