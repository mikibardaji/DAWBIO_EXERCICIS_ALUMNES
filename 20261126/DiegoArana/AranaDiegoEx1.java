import java.util.Scanner;

/**
 *
 * @author Diego Arana
 */
public class AranaDiegoEx1 {

    // Scanner global
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Primera pregunta
        String respuesta = PrimeraPregunta();
        int aciertos = respostaPrimera(respuesta);

        // Segunda pregunta
        String respuesta2 = preguntaSegona();
        aciertos = aciertos + respostaSegona(respuesta2);

        // Puntuación final
        System.out.println("Puntuacion: " + aciertos + " de 2");
    }

    // Método 1: primera pregunta
    public static String PrimeraPregunta() {
        System.out.println("¿Qué orgánulo de la célula");
        System.out.println("produce la mayor parte");
        System.out.println("de la energía (ATP)?");
        System.out.println("A. Ribosoma");
        System.out.println("B. Mitocondria");
        System.out.println("C. Núcleo");
        System.out.println("D. Lisosoma");
        String respuesta = sc.nextLine();

        // Devolvemos en mayúsculas
        return respuesta.toUpperCase();
    }

    // Método 2: comprobar primera respuesta
    public static int respostaPrimera(String respuesta) {
        // Limpiamos la respuesta
        respuesta = respuesta.trim().toUpperCase();

        switch (respuesta) {
            case "MITOCONDRIA":
                System.out.println("¡Acertaste! ¡Eres un biólogo!");
                return 1;

            case "RIBOSOMA":
                System.out.println("¡El ribosoma fabrica proteínas, no energía!");
                return 0;

            case "NÚCLEO":
            case "NUCLEO":
                System.out.println("El núcleo manda, ¡pero no da energía!");
                return 0;

            case "LISOSOMA":
                System.out.println("¡El lisosoma es el basurero de la célula!");
                return 0;

            default:
                System.out.println("Introduce una opción válida");
                return 0;
        }
    }

    // Método 3: segunda pregunta
    public static String preguntaSegona() {
        System.out.println("¿Cuál es el elemento químico");
        System.out.println("más abundante del universo?");
        System.out.println("A. Oxígeno");
        System.out.println("B. Helio");
        System.out.println("C. Hidrógeno");
        System.out.println("D. Carbono");
        String respuesta = sc.nextLine();

        // Devolvemos en mayúsculas
        return respuesta.toUpperCase();
    }

    // Método 4: comprobar segunda respuesta
    public static int respostaSegona(String respuesta) {
        // Limpiamos la respuesta
        respuesta = respuesta.trim().toUpperCase();

        switch (respuesta) {
            case "HIDRÓGENO":
            case "HIDROGENO":
                System.out.println("¡Acertaste! ¡Eres un científico!");
                return 1;

            case "OXÍGENO":
            case "OXIGENO":
                System.out.println("Respira hondo... ¡el oxígeno es el tercero!");
                return 0;

            case "HELIO":
                System.out.println("¡Casi! El helio es el segundo, ¡qué voz de pito!");
                return 0;

            case "CARBONO":
                System.out.println("¡El carbono es vida, pero no el universo!");
                return 0;

            default:
                System.out.println("Introduce una opción válida");
                return 0;
        }
    }
}
