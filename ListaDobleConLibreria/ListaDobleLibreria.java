package listadobleconlibreria;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListaDobleLibreria {
    public static void main(String[] args) {
        LinkedList<Integer> lista = new LinkedList<>();

        // Insertar elementos
        lista.add(10);
        lista.add(20);
        lista.add(30);

        System.out.println("Lista hacia adelante:");
        for (int num : lista) {
            System.out.print(num + " ");
        }

        // Eliminar elemento
        lista.remove(Integer.valueOf(20));
        System.out.println("\nDespués de eliminar 20:");
        for (int num : lista) {
            System.out.print(num + " ");
        }

        // Recorrer hacia atrás usando ListIterator
        System.out.println("\nLista hacia atrás:");
        ListIterator<Integer> it = lista.listIterator(lista.size());
        while (it.hasPrevious()) {
            System.out.print(it.previous() + " ");
        }
    }
}
