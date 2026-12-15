/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package objectes1;

// Per portar tots els objectes: import objectes.*;
import java.util.Scanner;
import objectes.Ampolla; //Falta majuscula al inicio (Objectes.Ampolla)
import objectes.Got; //Falta majuscula al inicio (Objectes.Got)

/**
 *
 * @author dsa1845
 */
public class Objectes1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Teoria Objectes Ampolles Gots
        Scanner lector = new Scanner(System.in);
        Ampolla bottle = new Ampolla();
        Got glass = new Got();
        Got glass2 = new Got();
        int sobra, vertido;
        boolean salir = false, acabar = true;

        //pruebasIniciales(bottle, glass, botle1, normalBottle, plasticBottle);
        //brazo que vierte liquido de la botella
        bottle.abrirTapon();
        //llenado de botella
        //int mlcapacidad = bottle.getCapacitatTotal();
        //bottle.llenarBotella(mlCapacidad);
        bottle.llenarBotella();
        System.out.println("Capacitat total botella: " + bottle.getCapacitatTotal() + " ml.");
        while (!bottle.estaVacia() && acabar == true) {
            // lleanr el vaso en cada vuelta y mostrar cuantos ml tiene...
            System.out.println("Omplint primer got: ");
            System.out.println("----------------------");
            do {
                vertido = bottle.verter(); //ok podre servir
                if (vertido == -1) {
                    System.out.println("Abriendo botella...");
                    bottle.abrirTapon();
                    vertido = bottle.verter();
                }
                System.out.println("Vertiendo liquido " + vertido);
                if (!glass.isLleno()) {
                    sobra = glass.rellenar(vertido);
                } else {
                    System.out.println("Vaso lleno ya no le tiro el liquido al vaso");
                    salir = true;
                }
                System.out.println("Botella le queda " + bottle.getmlActual() + " ml ");
                System.out.println("Vaso tiene " + glass.getmlActual() + " ml liquidos");
                System.out.println("Aprieta enter para volver a verter");
                lector.nextLine();

            } while (salir == false);

            System.out.println("Omplint segon got: ");
            System.out.println("----------------------");
            do {
                vertido = bottle.verter();
                if (vertido == -1) {
                    System.out.println("Abriendo botella...");
                    bottle.abrirTapon();
                    vertido = bottle.verter();
                }
                System.out.println("Vertiendo liquido " + vertido);
                if (!glass2.isLleno()) {
                    sobra = glass2.rellenar(vertido);
                } else {
                    System.out.println("Vaso lleno ya no le tiro el liquido al vaso");
                    salir = false;
                }
                System.out.println("Botella le queda " + bottle.getmlActual() + " ml ");
                System.out.println("Vaso tiene " + glass2.getmlActual() + " ml liquidos");
                System.out.println("Aprieta enter para volver a verter");
                lector.nextLine();

            } while (salir == true);
            
            acabar = false;

        }/* (Antes no era while sino if)
        else{
            System.out.println("No hay liquido");
        }
         */
        
        System.out.println("Gots emplenats 2 amb 200 ml cadascun.");
        System.out.println("ml de la botella restant: " + bottle.getmlActual());
        
        
    }

    public static void pruebasIniciales() { //Ampolla bottle, Got glass, Ampolla normalBottle, Ampolla plasticBottle (en teoria dentro del ()).
        Scanner lector = new Scanner(System.in);
        Ampolla bottle = new Ampolla();
        int botle1;
        Ampolla normalBottle = new Ampolla();
        Ampolla plasticBottle = new Ampolla(1500, "Plastic");
        System.out.println("Botella recien creada: " + bottle.getCapacitatTotal());
        bottle.setCapacitatTotal(500);
        System.out.println("Segona capacitat " + bottle.getCapacitatTotal());

        bottle.setmlActual(300);
        System.out.println(bottle.getCapacitatTotal());

        bottle.setmlActual(1000000000);
        System.out.println(bottle.getCapacitatTotal());

        System.out.println("Normal bottle capacitat: " + normalBottle.getCapacitatTotal());
        System.out.println("Normal bottle material: " + normalBottle.getMaterial());

        System.out.println("Personalitzat bottle capacitat: " + plasticBottle.getCapacitatTotal());
        System.out.println("Personalitzat bottle material: " + plasticBottle.getMaterial());

        //Crear 2 gots diferents.
        //Mostrar la capacitat total de cada got per consola i el seu material.
        Got normalGot = new Got();
        Got paperGot = new Got("Paper", 150);

        System.out.println("Got normal: " + normalGot.getMaterial() + " i " + normalGot.getCapacitat() + " ml.");
        System.out.println("Got paper: " + paperGot.getMaterial() + " i " + paperGot.getCapacitat() + " ml.");

        //Cridar al getter i setter de mlActuals.
        Got got = new Got();

        System.out.print("Introdueix el ml per al nou got de 200 ml: ");
        int x = lector.nextInt();
        got.setmlActual(x);
        System.out.println("ml actuals del got: " + got.getmlActual());
    }

}
