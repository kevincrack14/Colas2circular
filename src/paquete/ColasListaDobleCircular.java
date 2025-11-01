/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete;



import javax.swing.JOptionPane;

public class ColasListaDobleCircular {
    public static void main(String[] args) {
        NodoDobleCircular frente = null; // inicio de la cola
        NodoDobleCircular fin = null;    // final de la cola
        byte op = 0;

        while (op != 6) {
            op = Byte.parseByte(JOptionPane.showInputDialog("""
                    Digite una opción:
                    1. Insertar (Encolar)
                    2. Eliminar (Desencolar)
                    3. Mostrar desde el frente (↓)
                    4. Mostrar desde el fin (↑)
                    5. Mostrar circularmente
                    6. Salir
                    """));

            switch (op) {
                case 1 -> {
                    String valor = JOptionPane.showInputDialog("Digite el valor (String):");
                    NodoDobleCircular nuevo = new NodoDobleCircular(valor);

                    if (frente == null) { // primera inserción
                        frente = nuevo;
                        fin = nuevo;
                        frente.sig = frente;
                        frente.ant = frente;
                    } else {
                        fin.sig = nuevo;
                        nuevo.ant = fin;
                        nuevo.sig = frente;
                        frente.ant = nuevo;
                        fin = nuevo;
                    }
                }

                case 2 -> {
                    if (frente != null) {
                        JOptionPane.showMessageDialog(null, "Se eliminó: " + frente.dato);
                        if (frente == fin) { // solo un elemento
                            frente = null;
                            fin = null;
                        } else {
                            frente = frente.sig;
                            frente.ant = fin;
                            fin.sig = frente;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Underflow - cola vacía");
                    }
                }

                case 3 -> {
                    if (frente != null) {
                        NodoDobleCircular aux = frente;
                        String salida = "Cola desde el frente hacia el fin:\n\n";
                        do {
                            salida += "[" + aux.dato + "]\n";
                            aux = aux.sig;
                        } while (aux != frente);
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Cola vacía");
                    }
                }

                case 4 -> {
                    if (fin != null) {
                        NodoDobleCircular aux = fin;
                        String salida = "Cola desde el fin hacia el frente:\n\n";
                        do {
                            salida += "[" + aux.dato + "]\n";
                            aux = aux.ant;
                        } while (aux != fin);
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Cola vacía");
                    }
                }

                case 5 -> {
                    if (frente != null) {
                        NodoDobleCircular aux = frente;
                        String salida = "Recorrido circular (una vuelta completa):\n";
                        do {
                            salida += aux.dato + " → ";
                            aux = aux.sig;
                        } while (aux != frente);
                        salida += "(vuelve a " + frente.dato + ")";
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Cola vacía");
                    }
                }

                case 6 -> JOptionPane.showMessageDialog(null, "Gracias, programa finalizado");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        }
    }
}



