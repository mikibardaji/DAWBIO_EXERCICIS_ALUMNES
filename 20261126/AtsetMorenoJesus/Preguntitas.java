/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package preguntitas;

import java.util.Scanner;

/**
 *
 * @author jat0264
 */
public class Preguntitas {

    public static void main(String[] args) {
        String respuesta = PrimeraPregunta();
        int resultado = PrimeraResposta(respuesta);

        if (resultado == 1) {
            System.out.println("¡Has acertado!");
        } else {
            System.out.println("Has fallado. La respuesta correcta era la B (Talking Heads).");
        }
    }

    public static String PrimeraPregunta() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Cual de estas bandas no se formó en los años 80. \n A. The Smiths. \n B. Talking Heads. \n C. Metallica \n D. Depeche Mode");
        String respuesta = lector.nextLine().trim().toUpperCase();
        System.out.println("Tu respuesta es: " + respuesta);
        return respuesta;
    }

    public static int PrimeraResposta(String respuesta) {
        if ("B".equals(respuesta)) {
            return 1;
        }
        return 0;
    }
}
