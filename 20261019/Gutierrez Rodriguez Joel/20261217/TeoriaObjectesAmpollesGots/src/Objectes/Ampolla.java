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
        dosificador = 75;
        tap = false; //destapada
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
    {  //poden tenir validacions abans d'assignar o canviar el
        //valor de la propietat.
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

    public String getMaterial() {
        
        return this.material;
    }
    
    public void setContingut(String contingut)
    {
        
        if (contingut.isEmpty())
        {
            System.out.println("El contingut no te informació");
            //errors no els mostrarem el sout sino que retornaran
            //
        }
        else
        {
            this.contingut = contingut;
        }
    }
    
    public void abrirTapon()
    {
        this.tap = false;
    }
    
    public void cerrarTapon()
    {
        this.tap = true;
    }
    
    public boolean estaCerrada()
    {
        return this.tap;
    }
    /** tirare una dosis de dosificador
     * siempre que se pueda ....
     * @return ml vertidos
     */
    public int verter()
    {
        int mlVertidos;
        if (tap==false)
        {
            if (this.mlActual>= this.dosificador)
            {
                mlVertidos = this.dosificador;
                this.mlActual -= this.dosificador; // this.mlActual = this.mlActual - 75;
            }
            else
            {
                mlVertidos = this.mlActual;
                this.mlActual = 0;
            }
        }
        else
            {
         mlVertidos = -1;       
            }
        return mlVertidos;
    }
    /**
     * vacia la botella por completo , deja mlActua = 0
     * @return ml que tenia la botella, -1 si esta tapada
     */
    public int buidar()
    {
        if (tap==false)
        {
            contingut = "";
            int liquidBuidat = mlActual;
            mlActual = 0; //canvio
            return liquidBuidat;
        }
        else
        {
            return -1;
        }
    }
    
    public void llenarBotella()
    {
        mlActual = capacitatTotal;
        this.tap = true;
    }
    
    
    public void romperBotella()
    {
        material = "";
        capacitatTotal = 0;
        contingut = "";
        tap = false;
        dosificador = 0;
        mlActual = 0;          
    }
    
    public boolean estaVacia()
    {
        return this.mlActual == 0;
        /*if (this.mlActual == 0)
        {
            return true;
        }
        else
        {
            return false;
        }*/
    }
}
