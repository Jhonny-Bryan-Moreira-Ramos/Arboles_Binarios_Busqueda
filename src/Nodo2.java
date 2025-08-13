// Importa la clase JOptionPane desde el paquete javax.swing
import javax.swing.*;

// Definición de la clase Nodo2
public class Nodo2 {

    // Atributos privados de la clase
    private Nodo2 izq;  // Nodo hijo izquierdo
    private Nodo2 der;  // Nodo hijo derecho
    private int info;    // Valor almacenado en el nodo

    // Constructor que inicializa un nodo con un valor dado
    public Nodo2(int inf) {
        super();
        this.izq = null;
        this.der = null;
        this.info = inf;
    }

    // Constructor por defecto que no recibe parámetros
    public Nodo2() {
        super();
    }

    // Métodos de acceso para obtener y establecer el hijo izquierdo
    public Nodo2 getIzq() {
        return izq;
    }

    public void setIzq(Nodo2 izq) {
        this.izq = izq;
    }

    // Métodos de acceso para obtener y establecer el hijo derecho
    public Nodo2 getDer() {
        return der;
    }

    public void setDer(Nodo2 der) {
        this.der = der;
    }

    // Métodos de acceso para obtener y establecer el valor del nodo
    public int getInfo() {
        return info;
    }

    public void setInfo(int info) {
        this.info = info;
    }

    // Método para insertar un nuevo valor en el árbol
    public void insertar(int valorInsertar) {
        // Verifica si el valor a insertar es menor que el valor actual del nodo
        if (valorInsertar < this.info) {
            // Si el hijo izquierdo es nulo, crea un nuevo nodo con el valor y lo asigna como hijo izquierdo
            if (this.izq == null) {
                this.izq = new Nodo2(valorInsertar);
            } else {
                // Si el hijo izquierdo no es nulo, llama recursivamente al método insertar en el hijo izquierdo
                this.izq.insertar(valorInsertar);
            }
        } else {
            // Si el valor a insertar es mayor que el valor actual del nodo
            if (valorInsertar > this.info) {
                // Si el hijo derecho es nulo, crea un nuevo nodo con el valor y lo asigna como hijo derecho
                if (this.der == null) {
                    this.der = new Nodo2(valorInsertar);
                } else {
                    // Si el hijo derecho no es nulo, llama recursivamente al método insertar en el hijo derecho
                    this.der.insertar(valorInsertar);
                }
            } else {
                // Si el valor a insertar es igual al valor actual del nodo, muestra un mensaje de que el dato ya existe
                if (valorInsertar == this.info) {
                    JOptionPane.showMessageDialog(null, "El dato ya existe");
                }
            }
        }
    }
}
