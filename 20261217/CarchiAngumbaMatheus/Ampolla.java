/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objectes;

/**
 *
 * @author mabardaji
 */
public class Ampolla {
    //Atributs especifics
    private  String material; 
    private int capacitatTotal;
    private String contingut;
    private boolean tap;
    private int dosificador;
    private int mlActual;
    
    
    public Ampolla()
    {
        //ampolles vidre i de 500 ml
        material = "Vidre";
        capacitatTotal = 1000;
        contingut = "";
        mlActual = 0;
        tap = false;
        dosificador = 75;
    }
    
    public Ampolla(int capacitatNovaMaquina, String materiaNovaMaquina)
    {
        material = materiaNovaMaquina;
        capacitatTotal = capacitatNovaMaquina;
        contingut = "";
        mlActual = 0;
        dosificador = 55;
        tap = false;
    }
    //metodes
    //static NO
    //canviar el valor
    public void setCapacitatTotal(int novaCapacitat)
    {
        capacitatTotal = novaCapacitat; //canvia el valor d'un atribut
    }
    
    public int getCapacitatTotal()
    {
        return capacitatTotal;
    }
    
    public void setmlActual(int nouml)
    {
       if (nouml> capacitatTotal)
        {
            mlActual = capacitatTotal;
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
    
    public int getmlActual()
    {
        return mlActual;
    }

    public boolean estaVacia() {
        return (mlActual==0);
    }
    
    public String getMaterial() {
        return material;
    }
    
    /**
     * vacia botella por completo , deja mlActual = 0
     * @return ml que tena la botella. -1 si está tapada
     */
    public int buidar(){
        int liquidBuidat = mlActual;
        if (!tap) {
            mlActual = 0;
            contingut = "";
        } else {
            return -1;
        }        
        return liquidBuidat;
    }
    
    public void omplir() {
        if (!tap) {
            mlActual = capacitatTotal;
            tap = true;
        }
            
        
    }
    /**
     * tirará una dosis de dosificador ml de la botella siempre que se pueda
     * 
     * @return mlvertidos
     */
    public int verter(){
        int mlVertidos = mlActual;
        if (!tap) {
            if (mlActual>=dosificador) {
                mlActual -= dosificador;
                mlVertidos = dosificador;
            } else {
                mlVertidos = mlActual;
                mlActual = 0;
            }
        } else {
            mlVertidos = -1;
        }
        return mlVertidos;
    }
    
    public void romperBotella(){
        
    }
    
    public void abrirTapon() {
        tap = false;
    }
    
    public void cerrarTapon() {
        tap = true;
    }

    public boolean estaCerrada() {
        return this.tap;
    }
    
    
}
