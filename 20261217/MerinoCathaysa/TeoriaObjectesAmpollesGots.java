/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teoriaobjectesampollesgots;

import Objectes.Ampolla;
import Objectes.Got;
import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class TeoriaObjectesAmpollesGots {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ampolla bottle = new Ampolla();
        System.out.println("Botella recent creada-> " + bottle.getCapacitatTotal());

        Got glass = new Got();
        Got glass2 = new Got();

        Ampolla normalBottle = new Ampolla(); //constructur buit
        Ampolla plasticBottle = new Ampolla(1500, "Plastic"); //constructor parametre
        Scanner sc = new Scanner(System.in);
        int sobra;
        //pruebasIniciales(bottle, glass,  normalBottle, plasticBottle);
        //brazo que vierte liquido de la botella
        //bottle.abrirTapon();
        //llenado de botella
//       int mlCapacidad = bottle.getCapacitatTotal();
//       bottle.setmlActual(mlCapacidad);
        bottle.llenarBotella();
        while (!bottle.estaVacia()) {
            int vertido = bottle.verter(); //ok podre servir
            if (vertido == -1) {
                System.out.println("Abriendo botella... ");
                bottle.abrirTapon();
                vertido = bottle.verter();
            }
            //llenar el vaso en cada vuelta y mostrar cuantos ml tiene... 

            System.out.println("Vertiendo liquido " + vertido);
            if (!glass.isLleno()) {
                sobra = glass.rellenar(vertido);

                if (sobra > 0) {
                    glass2.rellenar(sobra);
                }
            } else if (!glass2.isLleno()) {
                sobra = glass2.rellenar(vertido);
            } else {
                System.out.println("Vasos llenos, ya no tiro más líquido");
            }

            System.out.println("Botella le queda " + bottle.getmlActual() + " ml ");
            
            
            System.out.println("El vaso 1 tiene " + glass.getMlActual() + " ml");
            System.out.println("El vaso 2 tiene " + glass2.getMlActual() + " ml");
            
            System.out.println("Aprieta enter para volver a verter");
            sc.nextLine();
        }

        System.out.println("Botella vacia");
//       else
//       {
//           System.out.println("no hay liquido");
//       }

    }

    public static void pruebasIniciales(Ampolla bottle, Got glass, Ampolla normalBottle, Ampolla plasticBottle) {
        bottle.setCapacitatTotal(500);
        System.out.println("Capacitat botella -> " + bottle.getCapacitatTotal());
        bottle.setmlActual(800);
        System.out.println("Ml que te la botella " + bottle.getmlActual());
        bottle.setmlActual(300);
        System.out.println("Ml que te la botella " + bottle.getmlActual());
        bottle.setmlActual(-100);
        System.out.println("-100 Ml que te la botella " + bottle.getmlActual());

        System.out.println("normalBottle capacitat -> " + normalBottle.getCapacitatTotal());
        System.out.println("normaBottle material -> " + normalBottle.getMaterial());
        System.out.println("plastic capacitat -> " + plasticBottle.getCapacitatTotal());
        System.out.println("plasticbottle material -> " + plasticBottle.getMaterial());

        //crear 2 gots 
        Got glass1 = new Got();
        Got glass2 = new Got("Paper", 150);
        // i mostrar la capacitat total de cada got per consolta
        //i el seu material
        System.out.println("Got 1 capacitat " + glass1.getCapacitatTotal());
        System.out.println("Got 2 capacitat " + glass2.getCapacitatTotal());
        System.out.println("Got 1 material " + glass1.getMaterial());
        System.out.println("Got 2 material " + glass2.getMaterial());

    }
}
