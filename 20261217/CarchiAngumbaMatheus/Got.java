/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objectes;

/**
 *
 * @author mabardaji
 */
public class Got {

    private String material;
    private int CapacitatTotal;
    private String contingut;
    private int mlActual;
    private int radiBase;

    public Got() {
        material = "Vidre";
        CapacitatTotal = 250;
        mlActual = 0;
        contingut = "";
        radiBase = 4;
    }

    public Got(String material, int capacitatTotal) {
        if (!material.equalsIgnoreCase("Vidre") && !material.equalsIgnoreCase("Paper")) {
            this.material = "Paper";
        } else {
            this.material = material;
        }
        this.CapacitatTotal = capacitatTotal;
        mlActual = 0;
        contingut = "";
        radiBase = 4;
    }

    public int getCapacitatTotal() {
        return CapacitatTotal;
    }

    public String getMaterial() {
        return material;
    }

    public int getmlActual() {
        return mlActual;
    }
    
    public int afegirMl(int afegit) {
       int rebosat = 0;
       mlActual += afegit;
       if (mlActual> CapacitatTotal) {
           rebosat = mlActual-CapacitatTotal;
           mlActual = CapacitatTotal;
       } 
       return rebosat;        
    }
    
    
    
    public void setMlActual(int nouml) {
       if (nouml> CapacitatTotal)
        {
            mlActual = CapacitatTotal;
        }
       else if(nouml<0)
       {
           mlActual = 0;
       }
       else
       {
           mlActual = nouml;
       }
    }
    
    public boolean estaPle() {
        return (mlActual==CapacitatTotal);
    }
    
    
    //tots els objectes tenen el constructor buit predefinit
    //els atributs es fiquen al seu valor per defecte
    // int a 0 , booleamn a true, String = null

    public String getContingut() {
        return contingut;
    }

    public int getMlActual() {
        return mlActual;
    }

    public int getRadiBase() {
        return radiBase;
    }
}
