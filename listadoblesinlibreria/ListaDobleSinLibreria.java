package listadoblesinlibreria;

public class ListaDobleSinLibreria {

    // Clase interna Nodo
    class Nodo {
        int dato;
        Nodo sig;
        Nodo ant;

        public Nodo(int dato) {
            this.dato = dato;
        }
    }

    // Punteros de la lista
    Nodo cabeza, cola;

    // Insertar al final
    public void insertar(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            cola.sig = nuevo;
            nuevo.ant = cola;
            cola = nuevo;
        }
    }

    // Eliminar un elemento específico
    public void eliminar(int dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato == dato) {
                if (actual.ant != null) actual.ant.sig = actual.sig;
                else cabeza = actual.sig;
                if (actual.sig != null) actual.sig.ant = actual.ant;
                else cola = actual.ant;
                break;
            }
            actual = actual.sig;
        }
    }

    // Mostrar lista hacia adelante
    public void mostrarAdelante() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.sig;
        }
        System.out.println();
    }

    // Mostrar lista hacia atrás
    public void mostrarAtras() {
        Nodo actual = cola;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.ant;
        }
        System.out.println();
    }

    // Método principal
    public static void main(String[] args) {
        ListaDobleSinLibreria lista = new ListaDobleSinLibreria();

        lista.insertar(10);
        lista.insertar(20);
        lista.insertar(30);

        System.out.println("Lista hacia adelante:");
        lista.mostrarAdelante();

        lista.eliminar(20);
        System.out.println("Despues de eliminar 20:");
        lista.mostrarAdelante();

        System.out.println("Lista hacia atras:");
        lista.mostrarAtras();
    }
}

