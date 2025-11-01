
package paquete;

class NodoDobleCircular {
    String dato;
    NodoDobleCircular sig;
    NodoDobleCircular ant;

    NodoDobleCircular(String d) {
        dato = d;
        sig = ant = null;
    }
}
