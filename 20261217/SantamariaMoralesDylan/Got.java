/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objectes;

/**
 *
 * @author dsa1845
 */
public class Got {

    //Atributs especifics
    private String material; //Objecta (conjunt de chars)
    private int capacitat; //Tipus primiriu
    private String contigut;
    private int mlActual;
    private double radiBase; //Tipus primiriu (el profe ha puesto int pero jo creo en double)    

    //Per defecte tots els objectes tenen el constructor buit predefinit.
    // Els atributs es fiquen al seu valor per defecte:
    // int --> 0
    // String --> null
    // bolean --> True
    //2 contructors:
    //1 per defecte per les maquines que creen els gots mes generals.
    public Got() {
        material = "Vidre";
        capacitat = 200;
        contigut = ""; //res
        mlActual = 0;
        radiBase = 4;
    }

    //1 altre per poder crear altres gots canviant-lo el material i la capacitat total.
    public Got(String materialNou, int capacitatNova) {
        material = materialNou; //Podria haver fet: this.material = material; (aqui material era variable aixi escrit dins del public)
        capacitat = capacitatNova; //El mateix que el comentat en material pero amb capacitat.
        contigut = "";
        mlActual = 0;
        radiBase = 4;
    }

    //Crear els metodes que ens retornis els valors dels atributs capacitat i material.
    public String getMaterial() {
        return material;
    }

    public int getCapacitat() {
        return capacitat;
    }

    //getter i setter pel atribut mlActuals.
    public int getmlActual() {
        return mlActual;
    }

    public void setmlActual(int mlActual) {
        if (mlActual > capacitat) {
            this.mlActual = capacitat;
        } else if (mlActual < 0) {
            this.mlActual = this.mlActual;
        } else {
            this.mlActual = mlActual;
        }
    }
    public boolean isLleno()
    {
        return this.mlActual == this.capacitat;
    }
    public int rellenar (int mlanyadir){
        int sobra = 0;
        if((this.mlActual + mlanyadir) < this.capacitat){
            this.mlActual += mlanyadir;
            sobra = 0;
        }else{
            sobra = this.mlActual + mlanyadir - this.capacitat;
            this.mlActual = this.capacitat;
        }
        return sobra;
        
    }
    
    //Fets amb el netbeand (insert code):

    public String getContigut() {
        return contigut;
    }

    public void setContigut(String contigut) {
        this.contigut = contigut;
    }
    
    
    
    
}
