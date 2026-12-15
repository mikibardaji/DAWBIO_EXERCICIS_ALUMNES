/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objectes;

/**
 *
 * @author dsa1845
 */
public class Ampolla {

    //Atributs especifis (en rosa els atributs)
    private String material; //Objecta (conjunt de chars) //public es para que salga con un . en el main, con public se le da permiso a salir (si tuviera private solo se puede usar dentro de aqui)
    private int capacitatTotal; //Tipus primiriu
    private String contigut;
    private boolean tap; //Tipus primiriu
    private int dosificador;
    private int mlActual;

    public Ampolla() { //Constructor que crea dades per defecte just despres del new.
        //ampolles vidre i de 500 ml.
        material = "Vidre";
        capacitatTotal = 1000;
        contigut = "";
        mlActual = 0;
        dosificador = 75;
        tap = false; //destapada
    }

    public Ampolla(int capacitatNovaMaquina, String materialNovaMaquina) {
        material = materialNovaMaquina;
        capacitatTotal = capacitatNovaMaquina;
        contigut = "";
        mlActual = 0;
        tap = false;
    }

    //Metodes
    //la majoria de metodes no son static
    //canviar el valor
    public void setCapacitatTotal(int novaCapacitat) {
        capacitatTotal = novaCapacitat; //canvia el valor d'un atribut.
    }

    public int getCapacitatTotal() {
        return capacitatTotal;
    }

    public void setmlActual(int noum1) {
        if (noum1 > capacitatTotal) { //Poden tenir validacions o comprovadors abans de donar valor a un atribut.
            mlActual = capacitatTotal;
        } else if (noum1 < 0) {
            mlActual = 0;
        } else {
            mlActual = noum1;
        }
    }

    public int getmlActual() {
        return mlActual;
    }

    public String getMaterial() { //Click dret --> insert code --> Getter --> Material
        return material;
    }

    public void setContigut(String contigut) {
        if (contigut.isEmpty()) {
            System.out.println("El contigut no te informacio");
        } else {
            this.contigut = contigut;
        }
    }

    //Metodes propis:
    public void abrirTapon() {
        this.tap = false;
    }

    public void cerrarTapo() {
        this.tap = true;
    }
    
    public boolean estaCerrada(){
        return this.tap;
    }

    /**
     * tirarse una dosis del dosificador siempre que se pueda...
     *
     * @return ml vertidos
     */
    public int verter() {
        int mlVertidos;
        if (tap == false) {

            if (this.mlActual >= 75) {
                mlVertidos = this.dosificador;
                this.mlActual -= 75; // this.mlActual = this.mlActual - 75;
            } else {
                mlVertidos = this.mlActual;
                this.mlActual = 0;
            }

        } else {
            mlVertidos = -1;
        }

        return mlVertidos;

    }

    /**
     * Vacia la botella por completo, deja mlActyual = 0.
     *
     * @return ml que tenia la botella, -1 si esta tapada.
     */
    public int buidar() {

        if (tap == false) {
            contigut = "";
            int liquidBuidat = mlActual;
            mlActual = 0;
            return liquidBuidat;
        } else {
            return -1; //Valor para saber que no se ha podido vaciar.
        }

    }
    
    public void llenarBotella(){
        mlActual = capacitatTotal;
        this.tap = true;
    }

    public void romperBotella() {
        material = "";
        capacitatTotal = 0;
        contigut = "";
        tap = false;
        dosificador = 0;
        mlActual = 0;
    }
    
    public boolean estaVacia(){
        return this.mlActual == 0; //Lo mismo que lo de abajo, pero el netbean lo resume en una linia.
        /*
        if(this.mlActual == 0){
        return true;
        }else{
        return false;
        }
         */
    }

}
