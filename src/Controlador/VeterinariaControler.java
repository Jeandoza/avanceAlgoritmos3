/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.*;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VeterinariaControler implements ActionListener {

    private FrmMenuPrincipal vistaMenu;
    private FrmRegistroMascota vistaRegistro;
    private FrmGestionDuenos vistaDuenos;
    private FrmTriajePilas vistaPilas;
    private FrmTurnosColas vistaColas;
    private FrmInventario vistaInventario; // Quinta ventana

    private ArregloPacientes modeloPacientes;
    private ListaEnlazada modeloDuenos;
    private PilaHistorial modeloPila;
    private ColaAtencion modeloCola;
    private ListaDoble modeloInventario;   // Estructura Semana 7

    private ArbolExpedientes modeloArbol;

    public VeterinariaControler(FrmMenuPrincipal menu, FrmRegistroMascota registro, FrmGestionDuenos gestionD,
            FrmTriajePilas triajeP, FrmTurnosColas turnosC, FrmInventario inventarioI) {
        this.vistaMenu = menu;
        this.vistaRegistro = registro;
        this.vistaDuenos = gestionD;
        this.vistaPilas = triajeP;
        this.vistaColas = turnosC;
        this.vistaInventario = inventarioI;

        this.modeloPacientes = new ArregloPacientes(10000);
        this.modeloDuenos = new ListaEnlazada();
        this.modeloPila = new PilaHistorial();
        this.modeloCola = new ColaAtencion();
        this.modeloInventario = new ListaDoble();

        // Listeners: Registro Mascotas
        this.vistaRegistro.btnGuardar.addActionListener(this);
        this.vistaRegistro.btnBurbuja.addActionListener(this);
        this.vistaRegistro.btnInsercion.addActionListener(this);
        this.vistaRegistro.btnSeleccion.addActionListener(this);
        this.vistaRegistro.btnVolver.addActionListener(this);

        // Listeners: Gestión Dueños
        this.vistaDuenos.btnEliminarDueno.addActionListener(this);
        this.vistaDuenos.btnMerge.addActionListener(this);
        this.vistaDuenos.btnQuick.addActionListener(this);
        this.vistaDuenos.btnShell.addActionListener(this);
        this.vistaDuenos.btnVolver.addActionListener(this);

        // Listeners: Pilas (Triaje)
        this.vistaPilas.btnPush.addActionListener(this);
        this.vistaPilas.btnPop.addActionListener(this);
        this.vistaPilas.btnPeek.addActionListener(this);
        this.vistaPilas.btnSize.addActionListener(this);
        this.vistaPilas.btnClear.addActionListener(this);
        this.vistaPilas.btnVolver.addActionListener(this);

        // Listeners: Colas (Turnos)
        this.vistaColas.btnEncolarBanio.addActionListener(this);
        this.vistaColas.btnAtenderBanio.addActionListener(this);
        this.vistaColas.btnVolver.addActionListener(this);

        // --- LISTENERS: INVENTARIO (LISTA DOBLE - SEMANA 7) ---
        this.vistaInventario.btnInsertarFinal.addActionListener(this);
        this.vistaInventario.btnInsertarInicio.addActionListener(this);
        this.vistaInventario.btnEliminarInicio.addActionListener(this);
        this.vistaInventario.btnEliminarFinal.addActionListener(this);
        this.vistaInventario.btnBuscarProd.addActionListener(this);
        this.vistaInventario.btnVolver.addActionListener(this);
        this.vistaInventario.btnBuscarProd.addActionListener(this);
        this.vistaInventario.btnVolver.addActionListener(this);

        this.vistaRegistro.btnAleatorio.addActionListener(this);
        this.vistaRegistro.btnEliminarTodo.addActionListener(this);
        this.vistaRegistro.btnBuscarBinario.addActionListener(this);
        this.vistaRegistro.btnModificar.addActionListener(this);
        this.vistaRegistro.btnEliminar.addActionListener(this);

        this.modeloArbol = new ArbolExpedientes();
        this.vistaRegistro.btnMostrarArbol.addActionListener(this);
        this.vistaRegistro.btnVerMatrices.addActionListener(this);
        this.vistaRegistro.btnEvidenciaAVL.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // --- NAVEGACIÓN ---
        if (e.getSource() == vistaRegistro.btnVolver) {
            vistaRegistro.setVisible(false);
        }
        if (e.getSource() == vistaDuenos.btnVolver) {
            vistaDuenos.setVisible(false);
        }
        if (e.getSource() == vistaPilas.btnVolver) {
            vistaPilas.setVisible(false);
        }
        if (e.getSource() == vistaColas.btnVolver) {
            vistaColas.setVisible(false);
        }
        if (e.getSource() == vistaInventario.btnVolver) {
            vistaInventario.setVisible(false);
        }

        // --- REGISTRO MASCOTAS ---
        if (e.getSource() == vistaRegistro.btnGuardar) {
            registrarTodo();
        }

        // --- ORDENAMIENTOS MASCOTAS ---
        if (e.getSource() == vistaRegistro.btnBurbuja) {
            botonBurbujaActionPerformed();
        }
        if (e.getSource() == vistaRegistro.btnInsercion) {
            botonInsercionActionPerformed();
        }
        if (e.getSource() == vistaRegistro.btnSeleccion) {
            botonSeleccionActionPerformed();
        }

        // --- ORDENAMIENTOS DUEÑOS ---
        if (e.getSource() == vistaDuenos.btnMerge || e.getSource() == vistaDuenos.btnQuick || e.getSource() == vistaDuenos.btnShell) {
            ordenarDueñosAvanzado(e);
        }
        if (e.getSource() == vistaDuenos.btnEliminarDueno) {
            eliminarDueno();
        }

        // --- PILAS: TRIAJE/CONSULTAS ---
        if (e.getSource() == vistaPilas.btnPush) {
            String texto = vistaPilas.txtHistorialClinico.getText();
            if (!texto.trim().isEmpty()) {
                modeloPila.push(texto);
                actualizarAreaPila();
                vistaPilas.txtHistorialClinico.setText("");
            }
        }
        if (e.getSource() == vistaPilas.btnPop) {
            if (modeloPila.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Pila vacía.");
            } else {
                JOptionPane.showMessageDialog(null, "Eliminado del tope:\n" + modeloPila.pop());
                actualizarAreaPila();
            }
        }
        if (e.getSource() == vistaPilas.btnPeek) {
            JOptionPane.showMessageDialog(null, "Tope actual:\n" + modeloPila.peek());
        }
        if (e.getSource() == vistaPilas.btnSize) {
            JOptionPane.showMessageDialog(null, "Tamaño: " + modeloPila.size());
        }
        if (e.getSource() == vistaPilas.btnClear) {
            modeloPila.clear();
            actualizarAreaPila();
        }

        // --- COLAS: TURNOS ---
        if (e.getSource() == vistaColas.btnEncolarBanio) {
            String nPerro = vistaColas.txtNombreBanio.getText();
            if (!nPerro.trim().isEmpty()) {
                modeloCola.registrarTurnoAlFinal(new Mascota(0, nPerro, "Estética", null));
                actualizarListaCola();
                vistaColas.txtNombreBanio.setText("");
            }
        }
        if (e.getSource() == vistaColas.btnAtenderBanio) {
            Mascota atendido = modeloCola.atenderSiguiente();
            if (atendido != null) {
                JOptionPane.showMessageDialog(null, "Atendiendo a: " + atendido.getNombre());
                actualizarListaCola();
            } else {
                JOptionPane.showMessageDialog(null, "Cola vacía.");
            }
        }

        // --- LÓGICA SEMANA 7: INVENTARIO (LISTA DOBLE) ---
        // Inserciones
        if (e.getSource() == vistaInventario.btnInsertarFinal) {
            registrarMedicina(false);
        }
        if (e.getSource() == vistaInventario.btnInsertarInicio) {
            registrarMedicina(true);
        }

// Eliminaciones
        if (e.getSource() == vistaInventario.btnEliminarInicio) {
            if (modeloInventario.isEmpty()) {
                JOptionPane.showMessageDialog(null, "La lista doble está vacía.");
            } else {
                Producto p = modeloInventario.eliminarDelInicio();
                JOptionPane.showMessageDialog(null, "Se eliminó del inicio: " + p.getNombre());
                actualizarTablaProductos();
            }
        }
        if (e.getSource() == vistaInventario.btnEliminarFinal) {
            if (modeloInventario.isEmpty()) {
                JOptionPane.showMessageDialog(null, "La lista doble está vacía.");
            } else {
                Producto p = modeloInventario.eliminarDelFinal();
                JOptionPane.showMessageDialog(null, "Se eliminó del final: " + p.getNombre());
                actualizarTablaProductos();
            }
        }

        if (e.getSource() == vistaRegistro.btnModificar) {
            try {
                // Validación inteligente: lee de txtBuscarId, si está vacío lee de txtId
                String idTexto = vistaRegistro.txtBuscarId.getText().trim();
                if (idTexto.isEmpty()) {
                    idTexto = vistaRegistro.txtId.getText().trim();
                }

                if (idTexto.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingrese el ID de la mascota a modificar.");
                    return;
                }

                int id = Integer.parseInt(idTexto);
                String nom = vistaRegistro.txtNombre.getText().trim();
                String esp = vistaRegistro.txtEspecie.getText().trim();

                // Ejecutar la actualización en el arreglo en memoria
                if (this.modeloPacientes.actualizar(id, nom, esp)) {
                    actualizarTablaMascotas(); // Refresca la tabla gráfica limpia
                    limpiarCampos();
                    JOptionPane.showMessageDialog(null, "¡Mascota modificada con éxito!");
                } else {
                    JOptionPane.showMessageDialog(null, "El ID " + id + " no existe en el sistema.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese un ID numérico válido.");
            }
        }

       if (e.getSource() == vistaRegistro.btnEliminar) {
    try {
        String idTexto = vistaRegistro.txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            idTexto = vistaRegistro.txtId.getText().trim();
        }

        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese el ID de la mascota a eliminar.");
            return;
        }

        int id = Integer.parseInt(idTexto);

        //  Ejecutar la compactación y borrado en el arreglo lineal
        if (this.modeloPacientes.eliminar(id)) {
            
            //  Eliminar también del árbol jerárquico aplicando rebalanceo AVL
            this.modeloArbol.eliminarMascotaArbol(id); 
            
            actualizarTablaMascotas(); // Refresca la tabla gráfica limpia
            limpiarCampos();
            JOptionPane.showMessageDialog(null, "¡Mascota eliminada del registro y del Árbol AVL de forma contigua!");
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró ninguna mascota con el ID " + id);
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Ingrese un ID numérico válido.");
    }
}


        if (e.getSource() == vistaInventario.btnBuscarProd) {
            buscarMedicina();
        }

        if (e.getSource() == vistaRegistro.btnAleatorio) {
            generarDatosAleatorios();
        }

        if (e.getSource() == vistaRegistro.btnEliminarTodo) { // Tu nuevo botón
            this.modeloArbol = new ArbolExpedientes(); // Esto limpia la memoria por completo al resetear
            eliminarTodo();
        }

        if (e.getSource() == vistaRegistro.btnBuscarBinario) {
            botonBuscarBinarioActionPerformed();
        }

        if (e.getSource() == vistaRegistro.btnMostrarArbol) { // ARBOL
            if (this.modeloPacientes.obtenerCantidadActual() == 0) {
                JOptionPane.showMessageDialog(null, "El árbol está vacío. Genere registros primero.", "Árbol ABB", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Opciones para el cuadro de diálogo
            String[] opciones = {"1. Inorden (Ordenar Tabla)", "2. Preorden (Muestra Texto)", "3. Postorden (Muestra Texto)"};

            String seleccion = (String) JOptionPane.showInputDialog(null,
                    "Seleccione el recorrido del Árbol ABB a demostrar:",
                    "Rúbrica Unidad 4 - Árboles Binarios",
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            if (seleccion != null) {
                if (seleccion.equals(opciones[0])) {
                    // EJECUTA EL ORDENAMIENTO DE LA TABLA (Tree Sort usando Inorden)
                    long tInicio = System.nanoTime();
                    this.modeloArbol.ordenarArregloConArbol(this.modeloPacientes.getLista());
                    long tFin = System.nanoTime();
                    actualizarTablaMascotas();
                    JOptionPane.showMessageDialog(null, "¡Tabla ordenada con Inorden (Tree Sort)!\nTardó: " + (tFin - tInicio) + " ns");

                } else if (seleccion.equals(opciones[1])) {
                    // MUESTRA EL RECORRIDO PREORDEN
                    String resultado = this.modeloArbol.obtenerPreorden();
                    String[] lineas = resultado.split("\n");
                    StringBuilder muestra = new StringBuilder("--- RECORRIDO PREORDEN (Raíz-Izq-Der) ---\n");
                    int limite = Math.min(lineas.length, 15);
                    for (int i = 0; i < limite; i++) {
                        muestra.append(lineas[i]).append("\n");
                    }
                    if (lineas.length > 15) {
                        muestra.append("... y ").append(lineas.length - 15).append(" nodos más.");
                    }
                    JOptionPane.showMessageDialog(null, muestra.toString(), "Recorrido Preorden", JOptionPane.INFORMATION_MESSAGE);

                } else if (seleccion.equals(opciones[2])) {
                    // MUESTRA EL RECORRIDO POSTORDEN
                    String resultado = this.modeloArbol.obtenerPostorden();
                    String[] lineas = resultado.split("\n");
                    StringBuilder muestra = new StringBuilder("--- RECORRIDO POSTORDEN (Izq-Der-Raíz) ---\n");
                    int limite = Math.min(lineas.length, 15);
                    for (int i = 0; i < limite; i++) {
                        muestra.append(lineas[i]).append("\n");
                    }
                    if (lineas.length > 15) {
                        muestra.append("... y ").append(lineas.length - 15).append(" nodos más.");
                    }
                    JOptionPane.showMessageDialog(null, muestra.toString(), "Recorrido Postorden", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }

        if (e.getSource() == vistaRegistro.btnVerMatrices) {
            // 1. Crear conceptualmente la matriz bidimensional de 5x5 para la veterinaria
            String[][] matrizCaniles = new String[5][5];
            java.util.Random rand = new java.util.Random();

            // Inicializar toda la matriz como Libre
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    matrizCaniles[i][j] = "[  Libre  ]";
                }
            }

            // 2. Si hay mascotas registradas, hospitalizamos unas cuantas al azar en la matriz
            int totalMascotas = this.modeloPacientes.obtenerCantidadActual();
            if (totalMascotas > 0) {
                int canilesAOcupar = Math.min(totalMascotas, 6); // Ocupamos máximo 6 jaulas aleatorias (poco densa)
                for (int k = 0; k < canilesAOcupar; k++) {
                    Mascota m = this.modeloPacientes.getPaciente(rand.nextInt(totalMascotas));
                    if (m != null) {
                        int filaPiso = rand.nextInt(5);
                        int colJaula = rand.nextInt(5);
                        matrizCaniles[filaPiso][colJaula] = "[ ID:" + m.getId() + " ]";
                    }
                }
            }

            // 3. Construir la vista de la matriz en una cadena de texto estructurada
            StringBuilder visualMatriz = new StringBuilder();
            visualMatriz.append("--- CONTROL DE HOSPITALIZACIÓN VETERINARIA ---\n\n");
            for (int i = 0; i < 5; i++) {
                visualMatriz.append("Piso ").append(i + 1).append(":  ");
                for (int j = 0; j < 5; j++) {
                    visualMatriz.append(matrizCaniles[i][j]).append("   ");
                }
                visualMatriz.append("\n\n");
            }

            // 4. Renderizar la matriz bidimensional en pantalla
            JOptionPane.showMessageDialog(null, visualMatriz.toString(), "Unidad 1: Estructuras Bidimensionales (Matrices)", JOptionPane.INFORMATION_MESSAGE);
        }

        if (e.getSource() == vistaDuenos.btnEliminarDueno) { // Ajusta el nombre de tu vista y botón
            try {
                String dniEliminar = vistaDuenos.txtDniBuscar.getText().trim(); // Lee el campo de texto de la imagen

                if (dniEliminar.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingrese un DNI para eliminar.", "Campo Vacío", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Ejecutar la eliminación real por ruptura de enlaces en la lista
                if (this.modeloDuenos.eliminarPorDni(dniEliminar)) {

                    // OBLIGATORIO: Limpiar y volver a pintar la tabla con los nodos restantes
                    actualizarTablaDuenos();

                    vistaDuenos.btnEliminarDueno.setText(""); // Limpia la cajita de texto
                    JOptionPane.showMessageDialog(null, "¡Dueño eliminado completamente de la lista dinámica!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "El DNI " + dniEliminar + " no se encuentra registrado.", "No Encontrado", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error al eliminar nodo: " + ex.getMessage());
            }
        }
        if (e.getSource() == vistaRegistro.btnEvidenciaAVL) {
            // 1. Limpiamos el árbol actual para la demostración pura
            this.modeloArbol = new ArbolExpedientes(); 

            System.out.println("\n==================================================");
            System.out.println("--- INICIANDO PRUEBA CONTROLADA DE BALANCEO AVL ---");
            System.out.println("==================================================");

            // 2. Insertamos datos de forma secuencial adrede para FORZAR rotaciones inmediatas
            System.out.println("\n[Paso 1] Insertando ID: 5000");
            this.modeloArbol.insertar(new Mascota(5000, "MascotaA", "Perro", null));

            System.out.println("\n[Paso 2] Insertando ID: 4000");
            this.modeloArbol.insertar(new Mascota(4000, "MascotaB", "Gato", null));

            // Al insertar el 3000, el factor de equilibrio del 5000 llegará a 2. ¡Forzará Rotación Derecha!
            System.out.println("\n[Paso 3] Insertando ID: 3000 (Aquí debe ocurrir el balanceo automático)");
            this.modeloArbol.insertar(new Mascota(3000, "MascotaC", "Loro", null));

            System.out.println("\n==================================================");
            System.out.println("--- FIN DE LA PRUEBA - REVISE LA CONSOLA DE NETBEANS ---");
            System.out.println("==================================================");

            JOptionPane.showMessageDialog(null, "¡Prueba ejecutada!\nRevise la consola (Output) abajo en NetBeans para ver el log explícito de la rotación.", 
                    "Evidencia AVL", JOptionPane.INFORMATION_MESSAGE);
        }

    }

    private void registrarMedicina(boolean alInicio) {
        try {
            String cod = vistaInventario.txtCodigo.getText();
            String nom = vistaInventario.txtNombreProd.getText();
            double pre = Double.parseDouble(vistaInventario.txtPrecio.getText());

            Producto p = new Producto(cod, nom, pre);

            if (alInicio) {
                modeloInventario.insertarAlInicio(p); // Operación de la Semana 7
            } else {
                modeloInventario.insertarAlFinal(p);  // Operación de la Semana 7
            }

            actualizarTablaProductos();
            vistaInventario.txtCodigo.setText("");
            vistaInventario.txtNombreProd.setText("");
            vistaInventario.txtPrecio.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Verifique los datos numéricos.");
        }
    }

    private void buscarMedicina() {
        String codBuscado = vistaInventario.txtBuscarCodigo.getText();
        Producto encontrado = modeloInventario.buscarPorCodigo(codBuscado);
        if (encontrado != null) {
            String info = "¡Producto Localizado!\nDescripción: " + encontrado.getNombre() + "\nPrecio: S/." + encontrado.getPrecio();
            JOptionPane.showMessageDialog(null, info, "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Código no registrado en el inventario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarTablaProductos() {
        DefaultTableModel tabla = (DefaultTableModel) vistaInventario.modeloTabla;
        tabla.setRowCount(0);
        NodoDoble temp = modeloInventario.getInicio();
        // Recorrido secuencial sobre enlaces dobles
        while (temp != null) {
            tabla.addRow(new Object[]{temp.producto.getCodigo(), temp.producto.getNombre(), temp.producto.getPrecio()});
            temp = temp.siguiente;
        }
    }

    private void actualizarAreaPila() {
        vistaPilas.txtAreaHistorialCompleto.setText("");
        NodoConsulta temp = modeloPila.getTope();
        while (temp != null) {
            vistaPilas.txtAreaHistorialCompleto.append("- " + temp.anotacion + "\n");
            temp = temp.siguiente;
        }
    }

    private void actualizarListaCola() {
        vistaColas.modeloListaBanio.clear();
        for (Mascota m : modeloCola.getListaTurnos()) {
            vistaColas.modeloListaBanio.addElement(m.getNombre());
        }
    }

    private void registrarTodo() {
        try {
            // 1. Capturar los datos de la interfaz gráfica
            int id = Integer.parseInt(vistaRegistro.txtId.getText());
            String dni = vistaRegistro.txtDniDueno.getText();
            String nomM = vistaRegistro.txtNombre.getText();
            String esp = vistaRegistro.txtEspecie.getText();
            String nomD = vistaRegistro.txtNombreDueno.getText();

            // 2. VALIDACIÓN DE DUPLICADOS (La solución al problema)
            if (modeloPacientes.existeId(id)) {
                JOptionPane.showMessageDialog(null, "Error: El ID de mascota " + id + " ya se encuentra registrado.", "Registro Duplicado", JOptionPane.WARNING_MESSAGE);
                return; // Detiene el método por completo para que no agregue nada
            }

            if (modeloDuenos.existeDni(dni)) {
                JOptionPane.showMessageDialog(null, "Error: El DNI de dueño " + dni + " ya se encuentra registrado.", "Registro Duplicado", JOptionPane.WARNING_MESSAGE);
                return; // Detiene el método por completo
            }

            // 3. Si pasa las validaciones, procede a guardar normalmente
            Dueno d = new Dueno(dni, nomD);
            Mascota m = new Mascota(id, nomM, esp, d);

            modeloDuenos.insertar(d);
            modeloPacientes.insertar(m);
            this.modeloArbol.insertar(m);

            // 4. Refrescar la interfaz y limpiar
            actualizarTablaMascotas();
            actualizarTablaDuenos();
            limpiarCampos();

            JOptionPane.showMessageDialog(null, "Registro completado con éxito.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error: Verifique que el ID sea un valor numérico válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar los datos.");

        }

    }

    private void ordenarDueñosAvanzado(ActionEvent e) {
        Dueno[] arr = modeloDuenos.obtenerComoArreglo();
        if (arr.length == 0) {
            return;
        }
        // 1. Declarar variables para medir el tiempo
        long tiempoInicio = 0;
        long tiempoFin = 0;
        String metodoUsado = "";

        if (e.getSource() == vistaDuenos.btnMerge) {
            metodoUsado = "Merge Sort";
            tiempoInicio = System.nanoTime();
            this.modeloDuenos.mergeSort(arr, 0, arr.length - 1);
            tiempoFin = System.nanoTime();

        } else if (e.getSource() == vistaDuenos.btnQuick) {
            metodoUsado = "Quick Sort";
            tiempoInicio = System.nanoTime();
            this.modeloDuenos.quickSort(arr, 0, arr.length - 1);
            tiempoFin = System.nanoTime();

        } else if (e.getSource() == vistaDuenos.btnShell) {
            metodoUsado = "Shell Sort";
            tiempoInicio = System.nanoTime();
            this.modeloDuenos.shellSort(arr);
            tiempoFin = System.nanoTime();
        }

        // 2. Calcular tiempo total
        long tiempoTotal = tiempoFin - tiempoInicio;

        // 3. Mostrar el cuadro flotante con el resultado
        if (!metodoUsado.isEmpty()) {
            // 1. Vaciamos la lista actual de forma segura para no romper la referencia global
            this.modeloDuenos.vaciarLista();

            // 2. Volvemos a insertar los elementos ordenados del arreglo dentro de la lista enlazada
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != null) {
                    this.modeloDuenos.insertar(arr[i]);
                }
            }

            // 3. Mostrar el cuadro de rendimiento exitoso
            JOptionPane.showMessageDialog(null, metodoUsado + " tardó: " + tiempoTotal + " ns", "Rendimiento Lista", JOptionPane.INFORMATION_MESSAGE);
        }

        // 4. Refrescar la tabla leyendo la lista enlazada ya sincronizada con el arreglo
        actualizarTablaDuenos();
    }

    private void actualizarTablaMascotas() {
        // 1. Obtener el modelo de la tabla e indicar que limpie las filas anteriores
        DefaultTableModel tabla = (DefaultTableModel) vistaRegistro.modeloTabla;
        tabla.setRowCount(0);

        // 2. Recorrer el arreglo de pacientes usando la cantidad actual de registros
        for (int i = 0; i < this.modeloPacientes.obtenerCantidadActual(); i++) {
            Mascota m = this.modeloPacientes.getPaciente(i);

            if (m != null) {
                // Creamos la fila con las 5 columnas requeridas
                Object[] fila = new Object[5];
                fila[0] = m.getId();
                fila[1] = m.getNombre();
                fila[2] = m.getEspecie();

                // Extraer los datos relacionales del objeto Dueno anidado
                if (m.getDueno() != null) {
                    fila[3] = m.getDueno().getDni();          // Columna DNI Dueño
                    fila[4] = m.getDueno().getNombre();       // Columna Nombre Dueño
                } else {
                    fila[3] = "Sin DNI";
                    fila[4] = "Sin Dueño";
                }

                // Agregar la fila limpia a la tabla de la interfaz gráfica
                tabla.addRow(fila);
            }
        }

        // 3. LA SOLUCIÓN DEL CONTADOR: Actualizar dinámicamente el texto de abajo
        int totalRegistrados = this.modeloPacientes.obtenerCantidadActual();
        vistaRegistro.lblContador.setText("Mascotas registradas: " + totalRegistrados);
    }

    private void actualizarTablaDuenos() {
        // 1. Obtener el modelo de la tabla visual de dueños usando tu variable real
        DefaultTableModel modeloTabla = (DefaultTableModel) vistaDuenos.modeloTabla;
        // (Nota: Si tu variable en la vista se llama 'modeloTablaDuenos' en lugar de 'modeloTabla', cámbiala aquí)

        // 2. LA CLAVE: Borrar por completo el dibujo anterior de la pantalla antes de redibujar
        modeloTabla.setRowCount(0);

        // 3. Recorrer la lista enlazada nodo por nodo desde la cabeza (inicio)
        Modelo.NodoDueno temp = this.modeloDuenos.getInicio(); // Usa getInicio() o .inicio según tu clase

        while (temp != null) {
            if (temp.dato != null) {
                // Creamos la fila limpia con las 2 columnas que se ven en tu pantalla
                Object[] fila = new Object[2];
                fila[0] = temp.dato.getDni().trim();    // Columna 1: DNI limpio
                fila[1] = temp.dato.getNombre().trim(); // Columna 2: Nombre Completo limpio

                // Insertar la fila de forma ordenada en la interfaz gráfica
                modeloTabla.addRow(fila);
            }
            // Avanzar de forma estrictamente secuencial al siguiente puntero de la memoria RAM
            temp = temp.siguiente;
        }
    }

    private void eliminarDueno() {
        // Usamos el componente real de tu lista: txtDniBuscar
        String dniInput = vistaDuenos.txtDniBuscar.getText().trim();

        if (modeloDuenos.eliminarPorDni(dniInput)) {
            actualizarTablaDuenos();
            JOptionPane.showMessageDialog(null, "¡Dueño eliminado completamente de la lista dinámica!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            vistaDuenos.txtDniBuscar.setText(""); // Limpia la cajita de texto después de borrar
        } else {
            JOptionPane.showMessageDialog(null, "El DNI " + dniInput + " no se encuentra registrado.", "Error al Eliminar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        vistaRegistro.txtId.setText("");
        vistaRegistro.txtNombre.setText("");
        vistaRegistro.txtDniDueno.setText("");
        vistaRegistro.txtNombreDueno.setText("");
        vistaRegistro.txtEspecie.setText("");
        vistaRegistro.txtBuscarId.setText("");
    }

    private void generarDatosAleatorios() {
        // 1. Bancos de datos de prueba
        String[] nombresMascotas = {"Luna", "Max", "Rocky", "Coco", "Toby", "Simba", "Bella", "Lucas"};
        String[] especies = {"Perro", "Gato", "Loro", "Conejo", "Hámster"};
        String[] nombresDuenos = {"Carlos", "Ana", "Luis", "Maria", "Pedro", "Sofia", "Juan", "Elena"};

        java.util.Random random = new java.util.Random();

        // 2. Crear una lista con 10,000 IDs únicos y barajarlos (desordenarlos)
        java.util.ArrayList<Integer> listaIds = new java.util.ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            listaIds.add(1000 + i); // IDs del 1000 al 10999
        }
        java.util.Collections.shuffle(listaIds); // <-- ESTO BARAJA E INVIERTE LOS IDS AL AZAR

        // 3. Bucle para insertar masivamente con IDs desordenados
        for (int i = 0; i < 10000; i++) {
            int id = listaIds.get(i); // Extrae el ID desordenado de la lista barajada
            String dni = String.valueOf(10000000 + random.nextInt(90000000));
            String nomM = nombresMascotas[random.nextInt(nombresMascotas.length)];
            String esp = especies[random.nextInt(especies.length)];
            String nomD = nombresDuenos[random.nextInt(nombresDuenos.length)];

            // Crear objetos e insertar en los modelos
            Dueno d = new Dueno(dni, nomD);
            Mascota m = new Mascota(id, nomM, esp, d);

            this.modeloDuenos.insertar(d);
            this.modeloPacientes.insertar(m);
            this.modeloArbol.insertar(m); // El árbol ahora sí trabajará acomodándolos
        }

        // 4. Refrescar la interfaz gráfica
        actualizarTablaMascotas();
        actualizarTablaDuenos();

        JOptionPane.showMessageDialog(null, "¡10,000 registros generados exitosamente!");
    }

    private void botonBurbujaActionPerformed() {
        long tiempoInicio = System.currentTimeMillis();
        modeloPacientes.ordenarPorBurbuja();
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;

        actualizarTablaMascotas();
        JOptionPane.showMessageDialog(null, "Burbuja tardó: " + tiempoTotal + " ms", "Tiempo de Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void botonInsercionActionPerformed() {
        long tiempoInicio = System.currentTimeMillis();
        modeloPacientes.ordenarPorInsercion();
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;

        actualizarTablaMascotas();
        JOptionPane.showMessageDialog(null, "Inserción tardó: " + tiempoTotal + " ms", "Tiempo de Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void botonSeleccionActionPerformed() {
        long tiempoInicio = System.currentTimeMillis();
        modeloPacientes.ordenarPorSeleccion();
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;

        actualizarTablaMascotas();
        JOptionPane.showMessageDialog(null, "Selección tardó: " + tiempoTotal + " ms", "Tiempo de Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarTodo() {
        // 1. Reiniciar las estructuras en memoria (Pone los índices a 0 o vacía los nodos)
        // Asegúrate de tener un método para reiniciar o simplemente vuelve a instanciarlos:
        modeloPacientes = new ArregloPacientes(10000);
        modeloDuenos = new ListaEnlazada(); // O la inicialización de tu lista enlazada
        this.modeloArbol = new ArbolExpedientes();

        // 2. Refrescar las tablas para que queden totalmente en blanco
        actualizarTablaMascotas();
        actualizarTablaDuenos();

        JOptionPane.showMessageDialog(null, "¡Se eliminaron todos los registros de la memoria!", "Sistema Limpio", JOptionPane.INFORMATION_MESSAGE);
    }

    private void botonBuscarBinarioActionPerformed() {
        try {
            // 1. Validar que la caja de texto no esté vacía
            String idTexto = vistaRegistro.txtBuscarId.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un ID en la caja de texto para buscar.", "Campo Vacío", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int idBuscar = Integer.parseInt(idTexto);

            // 2. OBLIGATORIO: Forzar el ordenamiento por Árbol (Tree Sort) antes de buscar
            // Esto garantiza que el arreglo esté 100% ordenado y la búsqueda binaria funcione a la primera
            this.modeloArbol.ordenarArregloConArbol(this.modeloPacientes.getLista());

            // 3. Medir el tiempo exacto de ejecución en nanosegundos
            long tiempoInicio = System.nanoTime();
            int posicion = this.modeloPacientes.busquedaBinaria(idBuscar);
            long tiempoFin = System.nanoTime();
            long tiempoTotal = tiempoFin - tiempoInicio;

            // 4. Evaluar el resultado de la búsqueda
            if (posicion != -1) {
                Mascota m = this.modeloPacientes.getPaciente(posicion);

                // Refrescar la tabla gráfica para mostrarla ordenada en pantalla
                actualizarTablaMascotas();

                // SELECCIÓN VISUAL: Resalta automáticamente en azul la fila de la mascota encontrada
                vistaRegistro.tblDatos.setRowSelectionInterval(posicion, posicion);

                JOptionPane.showMessageDialog(null,
                        "¡Mascota encontrada exitosamente!\n\n"
                        + "Posición en la Tabla: " + posicion + "\n"
                        + "ID: " + m.getId() + "\n"
                        + "Nombre Mascota: " + m.getNombre() + "\n"
                        + "Especie: " + m.getEspecie() + "\n"
                        + "Dueño: " + m.getDueno().getNombre() + "\n\n"
                        + "Tiempo de búsqueda: " + tiempoTotal + " ns",
                        "Búsqueda Exitosa", JOptionPane.INFORMATION_MESSAGE);

            } else {
                // Si el arreglo está ordenado y devuelve -1, es porque realmente no existe ese número
                JOptionPane.showMessageDialog(null, "La mascota con ID " + idBuscar + " no existe en el registro del sistema.", "No Encontrado", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número entero válido en el campo de búsqueda.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error inesperado durante la búsqueda: " + ex.getMessage(), "Error Crítico", JOptionPane.ERROR_MESSAGE);
        }
    }

}
