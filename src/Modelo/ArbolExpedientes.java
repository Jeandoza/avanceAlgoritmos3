package Modelo;

public class ArbolExpedientes {

    private NodoArbol raiz;

    public ArbolExpedientes() {
        this.raiz = null;
    }

    public void insertar(Mascota mascota) {
        this.raiz = insertarAVL(this.raiz, mascota);
    }

    private NodoArbol insertarAVL(NodoArbol nodo, Mascota mascota) {
        if (nodo == null) {
            System.out.println("[AVL LOG] Creando nuevo nodo para ID: " + mascota.getId());
            return new NodoArbol(mascota);
        }

        if (mascota.getId() < nodo.dato.getId()) {
            nodo.izquierdo = insertarAVL(nodo.izquierdo, mascota);
        } else if (mascota.getId() > nodo.dato.getId()) {
            nodo.derecho = insertarAVL(nodo.derecho, mascota);
        } else {
            return nodo;
        }

        nodo.altura = 1 + Math.max(obtenerAltura(nodo.izquierdo), obtenerAltura(nodo.derecho));

        int fe = obtenerFactorEquilibrio(nodo);
        System.out.println("[AVL LOG] Analizando Nodo: " + nodo.dato.getId() + " | Factor de Equilibrio: " + fe);

        if (fe > 1 && mascota.getId() < nodo.izquierdo.dato.getId()) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Desbalanceo Crítico (+2)! Ejecutando Rotación Simple a la Derecha.");
            return rotacionDerecha(nodo);
        }

        if (fe < -1 && mascota.getId() > nodo.derecho.dato.getId()) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Desbalanceo Crítico (-2)! Ejecutando Rotación Simple a la Izquierda.");
            return rotacionIzquierda(nodo);
        }

        if (fe > 1 && mascota.getId() > nodo.izquierdo.dato.getId()) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Quiebre detectado! Ejecutando Rotación Doble Izquierda-Derecha.");
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }

        if (fe < -1 && mascota.getId() < nodo.derecho.dato.getId()) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Quiebre detectado! Ejecutando Rotación Doble Derecha-Izquierda.");
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

// Método auxiliar indispensable para calcular el FE
    public int obtenerFactorEquilibrio(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return obtenerAltura(nodo.izquierdo) - obtenerAltura(nodo.derecho);
    }

    public void eliminarMascotaArbol(int id) {
        this.raiz = eliminarAVL(this.raiz, id);
    }

    private NodoArbol eliminarAVL(NodoArbol nodo, int id) {
        if (nodo == null) {
            return nodo;
        }

        if (id < nodo.dato.getId()) {
            nodo.izquierdo = eliminarAVL(nodo.izquierdo, id);
        } else if (id > nodo.dato.getId()) {
            nodo.derecho = eliminarAVL(nodo.derecho, id);
        } else {
            if ((nodo.izquierdo == null) || (nodo.derecho == null)) {
                NodoArbol temp = (nodo.izquierdo != null) ? nodo.izquierdo : nodo.derecho;
                if (temp == null) {
                    temp = nodo;
                    nodo = null;
                } else {
                    nodo = temp;
                }
                System.out.println("[AVL LOG] Removiendo ID: " + id + " de la estructura.");
            } else {
                NodoArbol temp = obtenerNodoMinimo(nodo.derecho);
                nodo.dato = temp.dato;
                nodo.derecho = eliminarAVL(nodo.derecho, temp.dato.getId());
            }
        }

        if (nodo == null) {
            return nodo;
        }

        nodo.altura = 1 + Math.max(obtenerAltura(nodo.izquierdo), obtenerAltura(nodo.derecho));

        int fe = obtenerFactorEquilibrio(nodo);
        System.out.println("[AVL LOG] Evaluando retorno por Nodo: " + nodo.dato.getId() + " | FE post-borrado: " + fe);

        if (fe > 1 && obtenerFactorEquilibrio(nodo.izquierdo) >= 0) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Desbalanceo por Borrado! Ejecutando Rotación Simple a la Derecha.");
            return rotacionDerecha(nodo);
        }
        if (fe > 1 && obtenerFactorEquilibrio(nodo.izquierdo) < 0) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Desbalanceo por Borrado! Ejecutando Rotación Doble Izquierda-Derecha.");
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }
        if (fe < -1 && obtenerFactorEquilibrio(nodo.derecho) <= 0) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Desbalanceo por Borrado! Ejecutando Rotación Simple a la Izquierda.");
            return rotacionIzquierda(nodo);
        }
        if (fe < -1 && obtenerFactorEquilibrio(nodo.derecho) > 0) {
            System.out.println("⚠️ [AVL ROTACIÓN] ¡Desbalanceo por Borrado! Ejecutando Rotación Doble Derecha-Izquierda.");
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    private NodoArbol obtenerNodoMinimo(NodoArbol nodo) {
        NodoArbol actual = nodo;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    // Recorrido Inorden para mostrar los datos de menor a mayor ID
    public String obtenerInorden() {
        StringBuilder sb = new StringBuilder();
        generarInorden(this.raiz, sb);
        return sb.toString();
    }

    private void generarInorden(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            generarInorden(nodo.izquierdo, sb);
            sb.append("ID: ").append(nodo.dato.getId()).append(" - Mascota: ").append(nodo.dato.getNombre()).append("\n");
            generarInorden(nodo.derecho, sb);
        }
    }

    // 1. RECORRIDO PREORDEN (Raíz - Izquierda - Derecha)
    public String obtenerPreorden() {
        StringBuilder sb = new StringBuilder();
        generarPreorden(this.raiz, sb);
        return sb.toString();
    }

    private void generarPreorden(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            sb.append("ID: ").append(nodo.dato.getId()).append(" - ").append(nodo.dato.getNombre()).append("\n"); // Raíz
            generarPreorden(nodo.izquierdo, sb); // Izquierda
            generarPreorden(nodo.derecho, sb);   // Derecha
        }
    }

    // 2. RECORRIDO POSTORDEN (Izquierda - Derecha - Raíz)
    public String obtenerPostorden() {
        StringBuilder sb = new StringBuilder();
        generarPostorden(this.raiz, sb);
        return sb.toString();
    }

    private void generarPostorden(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            generarPostorden(nodo.izquierdo, sb); // Izquierda
            generarPostorden(nodo.derecho, sb);   // Derecha
            sb.append("ID: ").append(nodo.dato.getId()).append(" - ").append(nodo.dato.getNombre()).append("\n"); // Raíz
        }
    }

    // Variable auxiliar para el índice del arreglo durante la reconstrucción
    private int indiceArreglo;

    public void ordenarArregloConArbol(Mascota[] arregloPacientes) {
        this.indiceArreglo = 0;
        recorridoModificarArreglo(this.raiz, arregloPacientes);
    }

    private void recorridoModificarArreglo(NodoArbol nodo, Mascota[] arregloPacientes) {
        if (nodo != null) {
            // 1. Visitar subárbol izquierdo (valores menores)
            recorridoModificarArreglo(nodo.izquierdo, arregloPacientes);

            // 2. Modificar el arreglo en la posición actual con el dato ordenado del árbol
            arregloPacientes[this.indiceArreglo] = nodo.dato;
            this.indiceArreglo++;

            // 3. Visitar subárbol derecho (valores mayores)
            recorridoModificarArreglo(nodo.derecho, arregloPacientes);
        }
    }

    // Ejemplo de cómo deben quedar tus métodos de rotación en el Modelo:
    private NodoArbol rotacionDerecha(NodoArbol y) {
        // EVIDENCIA EXPLÍCITA EN CONSOLA
        System.out.println("[AVL ALERT] Desbalanceo detectado. Ejecutando Rotación Simple a la Derecha en nodo: " + y.dato.getId());

        NodoArbol x = y.izquierdo;
        NodoArbol T2 = x.derecho;

        // Rotación
        x.derecho = y;
        y.izquierdo = T2;

        // Actualizar alturas
        y.altura = Math.max(obtenerAltura(y.izquierdo), obtenerAltura(y.derecho)) + 1;
        x.altura = Math.max(obtenerAltura(x.izquierdo), obtenerAltura(x.derecho)) + 1;

        return x; // Nueva raíz local
    }

    private NodoArbol rotacionIzquierda(NodoArbol x) {
        // EVIDENCIA EXPLÍCITA EN CONSOLA
        System.out.println("[AVL ALERT] Desbalanceo detectado. Ejecutando Rotación Simple a la Izquierda en nodo: " + x.dato.getId());

        NodoArbol y = x.derecho;
        NodoArbol T2 = y.izquierdo;

        // Rotación
        y.izquierdo = x;
        x.derecho = T2;

        // Actualizar alturas
        x.altura = Math.max(obtenerAltura(x.izquierdo), obtenerAltura(x.derecho)) + 1;
        y.altura = Math.max(obtenerAltura(y.izquierdo), obtenerAltura(y.derecho)) + 1;

        return y;
    }

    public int obtenerAltura(NodoArbol nodo) {
        if (nodo == null) {
            return 0; // Si el nodo no existe, su altura es cero
        }
        return nodo.altura;
    }

}
