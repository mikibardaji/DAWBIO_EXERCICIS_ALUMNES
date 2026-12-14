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
    //Atributs Objecte
    private String material; 
    private int CapacitatTotal;
    private String contingut;
    private int mlActual; // <-- 
    private int radiBase;
    
    
    //2 constructors
    //1 per defecte per les maquines que creen els gots mes generals
    public Got()
    {
        material = "Vidre";
        CapacitatTotal = 250;
        mlActual = 0;
        contingut = "";
        radiBase = 4;
    }
    //1 alter per poder crear altres gots canviant-lo el material i la capacitat total
    public Got(String material, int capacitatTotal)
    {
        if (!material.equalsIgnoreCase("Vidre") && !material.equalsIgnoreCase("Paper"))
        {
            this.material = "Paper";
        }
        else
        {
            this.material = material;
        }
        
        this.CapacitatTotal = capacitatTotal;
        mlActual = 0;
        contingut = "";
        radiBase = 4;
    }
    
    //crea els metodes que ens retornin els valors dels atributs mlActual i material
    public int getCapacitatTotal()
    {
        return CapacitatTotal;
    }
    
    
    public String getMaterial()
    {
        return material;
    }
   
    public int getMlActual()
    {
        return this.mlActual;
    }
    
    public int rellenar(int mlanyadir)
    {
        int sobra=0;
        if ((this.mlActual + mlanyadir) < this.CapacitatTotal)
        {
            this.mlActual += mlanyadir;
            sobra = 0;
        }
        else
        {
            sobra = this.mlActual + mlanyadir - this.CapacitatTotal;
            this.mlActual = this.CapacitatTotal;
        }
        return sobra;
        
    }
    
    public boolean isLleno()
    {
        return this.mlActual == this.CapacitatTotal;
    }
    public void setMlActual(int mlActual)
    {
        if (mlActual> this.CapacitatTotal)
        {
            mlActual = CapacitatTotal;
        }
       else if(mlActual<0)
       {
           this.mlActual = 0;
       }
       else
        this.mlActual  = mlActual;
    }
    
    
    //tots els objectes tenen el constructor buit predefinit
    //els atributs es fiquen al seu valor per defecte
    // int a 0 , booleamn a true, String = null

    public String getContingut() {
        return contingut;
    }

    public void setRadiBase(int radiBase) {
        this.radiBase = radiBase;
    }



    public int getRadiBase() {
        return radiBase;
    }
    
    
}
