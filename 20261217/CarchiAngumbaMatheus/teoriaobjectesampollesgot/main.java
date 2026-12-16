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
public class teoriaobjectesampollesgots {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ampolla bottle = new Ampolla();
        System.out.println("Botella recent creada -> " + bottle.getCapacitatTotal());
        Got glass = new Got();

        Ampolla normalBottle = new Ampolla(); //constructur buit
        Ampolla plasticBottle = new Ampolla(1500, "Plastic"); //constructor parametre

        // pruebasIniciales(bottle, glass, bottle1, normalbottle, plasticBottle);
        bottle.abrirTapon();
        bottle.omplir();
        Scanner lector = new Scanner(System.in);
        Got glass1 = new Got();
        Got glass2 = new Got("Paper", 150);
        Got glass3 = new Got("ceramica", 3000);
        //System.out.println(bottle.getmlActual());
        int mlVessats = 0;
        int mlVertidos = 0;
        //bottle.setmlActual(400);

        while (!bottle.estaVacia() && !(glass1.estaPle() && glass2.estaPle())) {
            if (!bottle.estaVacia()) {
                if (!glass1.estaPle()) {
                    bottle.abrirTapon();
                    mlVertidos = bottle.verter();
                    System.out.println("Vertiendo " + mlVertidos + " ml de liquido");
                    mlVessats = glass1.afegirMl(mlVertidos);
                    if (mlVessats > 0) {
                        System.out.println("S'HA SUPERAT LA CAPACITAT DEL GOT");
                        System.out.println("Han vessat " + mlVessats + " ml");
                    } else {
                        System.out.println("Ara el got 1 te " + glass1.getMlActual() + " ml");
                    }
                } else if (!glass2.estaPle()) {
                    bottle.abrirTapon();
                    mlVertidos = bottle.verter();
                    System.out.println("Vertiendo " + mlVertidos + " ml de liquido");
                    mlVessats = glass2.afegirMl(mlVertidos);
                    if (mlVessats > 0) {
                        System.out.println("S'HA SUPERAT LA CAPACITAT DEL GOT");
                        System.out.println("Han vessat " + mlVessats + " ml");
                    } else {
                        System.out.println("Ara el got 2 te " + glass2.getMlActual() + " ml");
                    }
                }
                System.out.println("Quedan " + bottle.getmlActual() + " ml a la ampolla");
            } else {
                System.out.println("No hay líquido");
            }
            System.out.println("Pulsa enter para continuar");
            lector.nextLine();
        }
        if (glass1.estaPle() && glass2.estaPle()) {
            System.out.println("S'han omplert els dos gots");
            System.out.println("Quedan " + bottle.getmlActual() + " ml a la ampolla");
        }
        else {
            System.out.println("S'ha buidat la ampolla");
            System.out.println("El got 1 te " + glass1.getMlActual() + " ml");
            System.out.println("El got 2 te " + glass2.getMlActual() + " ml");
            
        }
        

    }

}
