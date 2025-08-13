import javax.swing.*;

// Clase principal que contiene el método main
public class Main {

    // Método principal
    public static void main(String[] args) {
        // Se crea un objeto de la clase ArbolBB
        ArbolBB arb = new ArbolBB();

        // Variable para almacenar la opción elegida por el usuario
        int opcion;

        // Bucle que muestra el menú y realiza las operaciones hasta que el usuario elige salir (opción 5)
        do {
            // Se muestra el menú y se obtiene la opción elegida por el usuario
            opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "Escoja la opción que desea realizar en el árbol:" + ""
                            + "\n1.-Crear un árbol"
                            + "\n2.-Insertar un nodo"
                            + "\n3.-Buscar"
                            + "\n4.-Borrar un nodo"
                            + "\n5.-Salida",
                    "MENU",
                    JOptionPane.INFORMATION_MESSAGE));

            // Se utiliza un switch para ejecutar la acción correspondiente a la opción elegida
            switch (opcion) {
                case 1:
                    // Opción para crear un árbol y añadir nodos
                    int sw = 0;
                    do {
                        int valor = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el valor a insertar "));
                        arb.insertarNodo(valor);
                        // Se pregunta al usuario si desea seguir ingresando más nodos
                        sw = JOptionPane.showConfirmDialog(null, "¿Desea seguir ingresando más nodos?");
                    } while (sw == JOptionPane.YES_OPTION);
                    System.out.println("\t ARBOL BINARIO DE BUSQUEDA");
                    // Se muestra el árbol resultante después de insertar nodos
                    arb.recorridoInorden();
                    break;
                case 2:
                    // Opción para insertar un solo nodo en el árbol
                    int valor = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el valor a insertar "));
                    arb.insertarNodo(valor);
                    System.out.println("\t NUEVO ARBOL BINARIO DE BUSQUEDA");
                    // Se muestra el árbol resultante después de insertar un nodo
                    arb.recorridoInorden();
                    break;
                case 3:
                    // Opción para buscar un nodo en el árbol
                    arb.buscarABB(Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la clave a buscar")));
                    break;
                case 4:
                    // Opción para borrar un nodo del árbol
                    arb.borrarABB(Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la clave a borrar")));
                    System.out.println("\tNUEVO ARBOL");
                    // Se muestra el árbol resultante después de borrar un nodo
                    arb.recorridoInorden();
                    break;
                case 5:
                    // Opción para salir del programa
                    opcion = 5;
                    break;
                default:
                    break;
            }
        } while (opcion != 5);
    }
}
