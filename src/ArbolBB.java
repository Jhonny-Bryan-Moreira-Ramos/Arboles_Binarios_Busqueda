import javax.swing.*;

// Definición de la clase ArbolBB
public class ArbolBB {

    // Atributo que representa la raíz del árbol
    private Nodo2 raiz;

    // Constructor que inicializa un árbol vacío
    public ArbolBB() {
        this.raiz = null;
    }

    // Métodos de acceso para obtener y establecer la raíz del árbol
    public Nodo2 getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo2 raiz) {
        this.raiz = raiz;
    }

    // Método para insertar un nuevo nodo en el árbol
    public void insertarNodo(int valorInsertar) {
        if (this.raiz == null) {
            this.raiz = new Nodo2(valorInsertar);
        } else {
            this.raiz.insertar(valorInsertar);
        }
    }

    // Método para buscar un nodo con una clave específica en el árbol
    public void buscarABB(int clave) {
        Nodo2 aux2 = new Nodo2();
        aux2 = ayudanteBuscar(this.raiz, clave);
        System.out.println(aux2.getInfo());
    }

    // Método auxiliar para ayudar en la búsqueda de un nodo en el árbol
    Nodo2 aux = new Nodo2();
    public Nodo2 ayudanteBuscar(Nodo2 nod, int clave) {
        if (nod.getInfo() == clave) {
            JOptionPane.showMessageDialog(null, "Clave encontrada, sus datos son:" + nod.getInfo());
            this.aux = nod;
        } else {
            if (clave < nod.getInfo()) {
                if (nod.getIzq() != null) {
                    ayudanteBuscar(nod.getIzq(), clave);
                } else {
                    JOptionPane.showMessageDialog(null, "Clave No encontrada");
                }
            } else {
                if (clave > nod.getInfo()) {
                    if (nod.getDer() != null) {
                        ayudanteBuscar(nod.getDer(), clave);
                    } else {
                        JOptionPane.showMessageDialog(null, "Clave No encontrada");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Clave No encontrada");
                }
            }
        }
        return this.aux;
    }

    // Método para borrar un nodo con una clave específica en el árbol
    public void borrarABB(int clave) {
        Nodo2 nodBorrar = ayudanteBuscar(this.raiz, clave);
        if (nodBorrar != null) {
            if (nodBorrar.getIzq() == null && nodBorrar.getDer() == null) {
                this.aux = null;
                Nodo2 padre = buscarPadre(this.raiz, nodBorrar);
                if (padre.getIzq() != null) {
                    if (padre.getIzq().getInfo() == nodBorrar.getInfo()) {
                        padre.setIzq(null);
                    }
                }
                if (padre.getDer() != null) {
                    if (padre.getDer().getInfo() == nodBorrar.getInfo()) {
                        padre.setDer(null);
                    }
                }
                borrarNodo(this.raiz, padre);
                System.out.println("\n Se ha borrado la clave: " + clave);
            }
            if (nodBorrar.getIzq() == null && nodBorrar.getDer() != null) {
                this.aux = null;
                Nodo2 padre = buscarPadre(this.raiz, nodBorrar);
                if (padre.getIzq() != null) {
                    if (padre.getIzq().getInfo() == nodBorrar.getInfo()) {
                        padre.setIzq(nodBorrar.getDer());
                    }
                }
                if (padre.getDer() != null) {
                    if (padre.getDer().getInfo() == nodBorrar.getInfo()) {
                        padre.setDer(nodBorrar.getDer());
                    }
                }
                borrarNodo(this.raiz, padre);
                System.out.println("\n Se ha borrado la clave: " + clave);
            }
            if (nodBorrar.getIzq() != null && nodBorrar.getDer() == null) {
                this.aux = null;
                Nodo2 padre = buscarPadre(this.raiz, nodBorrar);
                if (padre.getIzq().getInfo() == nodBorrar.getInfo()) {
                    padre.setIzq(nodBorrar.getIzq());
                }
                if (padre.getDer().getInfo() == nodBorrar.getInfo()) {
                    padre.setDer(nodBorrar.getIzq());
                }
                borrarNodo(this.raiz, padre);
                System.out.println("\n Se ha borrado la clave: " + clave);
            }
            if (nodBorrar.getIzq() != null && nodBorrar.getDer() != null) {
                this.aux = null;
                Nodo2 sucesor = buscarSucesor(nodBorrar.getDer());
                this.aux = null;
                borrarABB(sucesor.getInfo());
                borrarNodoCaso3(this.raiz, nodBorrar, sucesor.getInfo());
                System.out.println("\n Se ha borrado la clave: " + clave);
            }
        }
    }

    // Método auxiliar para borrar un nodo específico
    private void borrarNodo(Nodo2 raiz, Nodo2 padre) {
        if (padre.getInfo() == this.raiz.getInfo()) {
            Nodo2 sucesor = buscarSucesor(padre.getDer());
            this.raiz = sucesor;
        } else {
            if (padre.getInfo() == raiz.getInfo()) {
                raiz = padre;
            } else {
                if (padre.getInfo() < raiz.getInfo()) {
                    borrarNodo(raiz.getIzq(), padre);
                }
                if (padre.getInfo() > raiz.getInfo()) {
                    borrarNodo(raiz.getDer(), padre);
                }
            }
        }
    }

    // Método auxiliar para borrar un nodo en el caso 3 (tiene dos hijos)
    private void borrarNodoCaso3(Nodo2 raiz, Nodo2 nodBorrar, int sucesor) {
        if (raiz.getInfo() == nodBorrar.getInfo()) {
            raiz.setInfo(sucesor);
        } else {
            if (nodBorrar.getInfo() < raiz.getInfo()) {
                borrarNodoCaso3(raiz.getIzq(), nodBorrar, sucesor);
            }
            if (nodBorrar.getInfo() > raiz.getInfo()) {
                borrarNodoCaso3(raiz.getDer(), nodBorrar, sucesor);
            }
        }
    }

    // Método auxiliar para buscar el padre de un nodo específico
    private Nodo2 buscarPadre(Nodo2 raiz, Nodo2 clave) {
        if (this.raiz.getInfo() == clave.getInfo()) {
            this.aux = this.raiz;
        } else {
            if (clave.getInfo() < raiz.getInfo()) {
                if (raiz.getIzq().getInfo() == clave.getInfo()) {
                    this.aux = raiz;
                } else {
                    buscarPadre(raiz.getIzq(), clave);
                }
            } else {
                if (raiz.getDer().getInfo() == clave.getInfo()) {
                    this.aux = raiz;
                } else {
                    buscarPadre(raiz.getDer(), clave);
                }
            }
        }
        return this.aux;
    }

    // Método auxiliar para buscar el sucesor de un nodo específico
    private Nodo2 buscarSucesor(Nodo2 sucesor) {
        if (sucesor.getIzq() != null) {
            buscarSucesor(sucesor.getIzq());
        } else {
            this.aux = sucesor;
        }
        return this.aux;
    }

    // Método para realizar el recorrido inorden del árbol
    public void recorridoInorden() {
        ayudanteInorden(this.raiz);
    }

    // Método auxiliar para realizar el recorrido inorden recursivamente
    public void ayudanteInorden(Nodo2 nod) {
        if (nod == null) {
            return;
        }
        ayudanteInorden(nod.getIzq());
        System.out.println("\t" + nod.getInfo());
        ayudanteInorden(nod.getDer());
    }

    // Método no implementado
    private String BuscarABB(int clave) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
