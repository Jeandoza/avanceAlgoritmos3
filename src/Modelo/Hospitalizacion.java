package Modelo;

public class Hospitalizacion {
    // Matriz de 5 pisos x 5 jaulas
    private Mascota[][] caniles; 

    public Hospitalizacion() {
        this.caniles = new Mascota[5][5]; // Inicializa vacía (todos null)
    }

    // Asignar una mascota a una celda específica de la matriz
    public boolean asignarCanil(int piso, int jaula, Mascota mascota) {
        if (piso >= 0 && piso < 5 && jaula >= 0 && jaula < 5) {
            if (caniles[piso][jaula] == null) { // Si está libre
                caniles[piso][jaula] = mascota;
                return true;
            }
        }
        return false; // Ocupado o fuera de rango
    }

    public Mascota[][] getCaniles() {
        return this.caniles;
    }
}

