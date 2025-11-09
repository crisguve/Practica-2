package semana10;

import java.util.ArrayList;
import java.util.List;

public class ArbolB_Plus {

    //Atributos
    private final int orden;
    private NodoArbolB_Plus raiz;

    //Constructor
    public ArbolB_Plus(int orden) {
        this.orden = orden;
        raiz = new NodoArbolB_Plus(true);
    }

    //Inserción de una llave en el árbol
    public void Insetar(int Clave) {
        if (this.raiz.getClaves().size() == orden - 1) {
            NodoArbolB_Plus nuevaRaiz = new NodoArbolB_Plus(false);
            nuevaRaiz.getHijos().add(this.raiz);
            DividirHijo(nuevaRaiz, 0);
            this.raiz = nuevaRaiz;
        }
        InsertarNoLLeno(this.raiz, Clave);
    }

    //Inserción privada
    private void InsertarNoLLeno(NodoArbolB_Plus nodo, int Clave) {
        int i = nodo.getClaves().size() - 1;
        if (nodo.esHoja()) {
            while (i >= 0 && Clave < nodo.getClaves().get(i)) {
                i--;
            }
            nodo.getClaves().add(i + 1, Clave);
        } else {
            while (i >= 0 && Clave < nodo.getClaves().get(i)) {
                i--;
            }
            i++;
            NodoArbolB_Plus hijo = nodo.getHijos().get(i);
            if (hijo.getClaves().size() == orden - 1) {
                DividirHijo(nodo, i);
                if (Clave > nodo.getClaves().get(i)) {
                    i++;
                }
            }
            InsertarNoLLeno(nodo.getHijos().get(i), Clave);
        }
    }

    //Dividir un nodo que esté lleno
    private void DividirHijo(NodoArbolB_Plus padre, int indice) {
        NodoArbolB_Plus nodoLleno = padre.getHijos().get(indice);
        NodoArbolB_Plus nuevoNodo = new NodoArbolB_Plus(nodoLleno.esHoja());
        int mitad = orden / 2;

        if (nodoLleno.esHoja()) {
            // Para hojas: mover la mitad derecha al nuevo nodo
            nuevoNodo.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(mitad, nodoLleno.getClaves().size())));
            nodoLleno.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(0, mitad)));

            // La clave promotora será la primera clave del nuevo nodo (separador)
            int llaveMedia = nuevoNodo.getClaves().get(0);

            padre.getClaves().add(indice, llaveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        } else {
            // Para nodos internos: subir la clave central, repartir hijos
            int llaveMedia = nodoLleno.getClaves().get(mitad);
            nuevoNodo.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(mitad + 1, nodoLleno.getClaves().size())));
            nodoLleno.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(0, mitad)));

            nuevoNodo.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(mitad + 1, nodoLleno.getHijos().size())));
            nodoLleno.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(0, mitad + 1)));

            padre.getClaves().add(indice, llaveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        }
    }

    //Búsqueda
    public boolean buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    private boolean buscarNodo(NodoArbolB_Plus nodo, int llave) {
        int i = 0;
        while (i < nodo.getClaves().size() && llave > nodo.getClaves().get(i)) {
            i++;
        }
        if (i < nodo.getClaves().size() && llave == nodo.getClaves().get(i)) {
            return true;
        }
        if (nodo.esHoja()) {
            return false;
        } else {
            return buscarNodo(nodo.getHijos().get(i), llave);
        }
    }

    //======================================================
    // ELIMINACIÓN SIMPLE (sin fusiones) y RECONSTRUCCIÓN DE CLAVES INTERNAS
    //======================================================

    //Eliminación pública
    public void eliminar(int llave) {
        // Eliminar de la hoja que corresponda
        eliminarEnHoja(raiz, llave);

        // Si la raiz quedó vacía y tiene un único hijo, colapsar la raíz
        if (!raiz.esHoja() && raiz.getClaves().isEmpty() && raiz.getHijos().size() == 1) {
            raiz = raiz.getHijos().get(0);
        }

        // Reconstruir claves internas para que los separadores estén en coherencia
        reconstruirClavesInternas(raiz);
    }

    //Desciende hasta la hoja que debería contener la llave y la elimina si existe
    private void eliminarEnHoja(NodoArbolB_Plus nodo, int llave) {
        int i = 0;
        while (i < nodo.getClaves().size() && llave > nodo.getClaves().get(i)) {
            i++;
        }

        if (nodo.esHoja()) {
            if (i < nodo.getClaves().size() && nodo.getClaves().get(i) == llave) {
                nodo.getClaves().remove(i);
                System.out.println("Llave " + llave + " eliminada correctamente.");
            } else {
                System.out.println("Llave " + llave + " no encontrada en las hojas.");
            }
        } else {
            // Si la llave coincide con una clave interna, igualmente descendemos al hijo correspondiente
            if (i < nodo.getClaves().size() && llave == nodo.getClaves().get(i)) {
                // En B-trees la llave puede estar conceptualmente en la hoja; descendemos al hijo derecho
                i++;
            }
            eliminarEnHoja(nodo.getHijos().get(i), llave);
        }
    }

    //Reconstruye las claves internas a partir de las claves primeras de cada hijo
    //Esto asegura que los separadores sigan representando correctamente los límites entre hijos,
    //sin intentar redistribuir o fusionar nodos (que sería más complejo).
    private void reconstruirClavesInternas(NodoArbolB_Plus nodo) {
        if (nodo.esHoja()) {
            return;
        }

        // Primero reconstruir en todos los hijos
        for (NodoArbolB_Plus hijo : nodo.getHijos()) {
            reconstruirClavesInternas(hijo);
        }

        // Ahora reconstruir las claves de este nodo basadas en los hijos actuales.
        // Las claves de un nodo interno se colocan normalmente como la primera clave
        // del hijo i (para i >= 1). Aquí formamos la lista limpia.
        List<Integer> nuevasClaves = new ArrayList<>();
        for (int i = 1; i < nodo.getHijos().size(); i++) {
            NodoArbolB_Plus hijo = nodo.getHijos().get(i);
            // Si el hijo está vacío (posible en esta implementación sencilla), lo saltamos
            if (hijo.getClaves().isEmpty()) {
                continue;
            }
            nuevasClaves.add(hijo.getClaves().get(0));
        }
        nodo.setClaves(nuevasClaves);
    }

    //======================================================
    // Recorrido por rango (muestra los valores desde una clave inicial)
    //======================================================

    public void recorrer(int claveInicio, int n) {
        List<Integer> resultado = new ArrayList<>();
        recorrerNodo(raiz, claveInicio, n, resultado);
        System.out.println("Recorrido desde " + claveInicio + ": " + resultado);
    }

    private void recorrerNodo(NodoArbolB_Plus nodo, int claveInicio, int n, List<Integer> resultado) {
        int i = 0;
        while (i < nodo.getClaves().size() && nodo.getClaves().get(i) < claveInicio) {
            i++;
        }

        if (nodo.esHoja()) {
            while (i < nodo.getClaves().size() && resultado.size() < n) {
                resultado.add(nodo.getClaves().get(i));
                i++;
            }
            // Nota: en una implementación B+ real usaríamos siguienteHoja para continuar rápidamente.
            // Aquí, para simplicidad, si aún faltan elementos, seguimos buscando recursivamente en la estructura.
            if (resultado.size() < n) {
                // Intentar buscar en hojas "siguientes" descendiendo desde la raíz — aproximación sencilla:
                // empezamos desde la raíz y buscamos la primera clave > última añadida y repetimos.
                if (!resultado.isEmpty()) {
                    int ultima = resultado.get(resultado.size() - 1);
                    recorrer(ultima + 1, n - resultado.size());
                }
            }
        } else {
            if (i < nodo.getHijos().size()) {
                recorrerNodo(nodo.getHijos().get(i), claveInicio, n, resultado);
            }
            // si todavía necesitamos más y hay más hijos, seguir revisando
            while (i < nodo.getClaves().size() && resultado.size() < n) {
                if (i + 1 < nodo.getHijos().size()) {
                    recorrerNodo(nodo.getHijos().get(i + 1), claveInicio, n, resultado);
                }
                i++;
            }
        }
    }

    //======================================================
    // Impresiones
    //======================================================

    public void imprimirArbol() {
        imprimirNodo(raiz, "", true);
    }

    private void imprimirNodo(NodoArbolB_Plus nodo, String indentificacion, boolean esUltimo) {
        System.out.println(indentificacion + "+- " + (nodo.esHoja() ? "Hoja" : "Interno") + " Nodo: " + nodo.getClaves());
        indentificacion += esUltimo ? "   " : "|  ";
        for (int i = 0; i < nodo.getHijos().size(); i++) {
            imprimirNodo(nodo.getHijos().get(i), indentificacion, i == (nodo.getHijos().size() - 1));
        }
    }
}
