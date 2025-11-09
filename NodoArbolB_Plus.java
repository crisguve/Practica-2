package semana10;

import java.util.ArrayList;
import java.util.List;


public class NodoArbolB_Plus {

    //Atributos 
    private boolean esHoja;
    private List <Integer> listaClaves;
    private List<NodoArbolB_Plus> listaHijos;
    private ArrayList<String>Datos;
    private NodoArbolB_Plus SiguienteHoja;


    //Metodos
    //Constructor
    public NodoArbolB_Plus(boolean esHoja){
       this. esHoja=esHoja;
       this.listaClaves=new ArrayList<>();
       this.listaHijos=new ArrayList<>();
        if (esHoja) {
            this.Datos = new ArrayList<>();
            this.SiguienteHoja = null;
        } else {
            this.Datos = null;
            this.SiguienteHoja = null;
        }
    
    }

    //Getters 
    public boolean esHoja(){
        return esHoja;
    }

    public List<Integer> getClaves(){
        return listaClaves;
    }

    public List<NodoArbolB_Plus> getHijos(){
        return listaHijos;
    }

    public List<String> getDatos(){
        return Datos;
    }

    public NodoArbolB_Plus getSiguiente(){
        return SiguienteHoja;
    }

    //Setters 

    public void setClaves(List<Integer> Claves){
        this.listaClaves=Claves;
    }

    public void setHijos(List<NodoArbolB_Plus> Hijos){
        this.listaHijos=Hijos;
    }

    public void setDatos(ArrayList<String> Datos){
        this.Datos=Datos;
    }

    public void setSiguiente(NodoArbolB_Plus Siguiente){
        this.SiguienteHoja=Siguiente;
    }
}
