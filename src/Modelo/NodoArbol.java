package Modelo;

public class NodoArbol {
    public Mascota dato;
    public NodoArbol izquierdo;
    public NodoArbol derecho;
    public int altura; // <-- OBLIGATORIO PARA ÁRBOLES AVL

    public NodoArbol(Mascota mascota) {
        this.dato = mascota;
        this.izquierdo = null;
        this.derecho = null;
        this.altura = 1; // Todo nodo nuevo nace con altura 1
    }
}


