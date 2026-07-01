
package Modelo;


public class NodoDueno {
    
     public Dueno dato;
    public NodoDueno siguiente;

    public NodoDueno(Dueno dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
