package teoriaobjectesampollesgots;

import Objectes.Ampolla;
import Objectes.Got;
import java.util.Scanner;

public class TeoriaObjectesAmpollesGots {

    public static void main(String[] args) {

        Ampolla bottle = new Ampolla();

        Got glass = new Got();
        Got glass2 = new Got();

        Ampolla normalBottle = new Ampolla();
        Ampolla plasticBottle = new Ampolla(1500, "Plastic");

        Scanner sc = new Scanner(System.in);

        int sobra;
        int vertido;

        bottle.llenarBotella();

        while (bottle.getmlActual() > 0)
        {
            vertido = bottle.verter();

            if (vertido == -1)
            {
                System.out.println("Abriendo botella...");
                bottle.abrirTapon();
                vertido = bottle.verter();
            }

            System.out.println("Vertiendo liquido " + vertido);

            // Llenar el primer vaso
            if (!glass.isLleno())
            {
                sobra = glass.rellenar(vertido);

                if (sobra > 0)
                {
                    glass2.rellenar(sobra);
                }
            }

            // Llenar el segundo vaso
            else if (!glass2.isLleno())
            {
                sobra = glass2.rellenar(vertido);
            }

            System.out.println("Botella le queda "
                    + bottle.getmlActual() + " ml");

            System.out.println("Vaso 1 tiene "
                    + glass.getMlActual() + " ml liquidos");

            System.out.println("Vaso 2 tiene "
                    + glass2.getMlActual() + " ml liquidos");

            // Comprobar si los dos vasos estan llenos
            if (glass.isLleno() && glass2.isLleno())
            {
                System.out.println("Gots plens...");
                break;
            }

            System.out.println("Aprieta enter para volver a verter");
            sc.nextLine();
        }

        sc.close();
    }
}
