package proyecto.pkgfinal.grupo.pkg3;

import java.util.PriorityQueue;

public class ListaEnlazadaTareas {
    private NodoTarea cabeza;

    public ListaEnlazadaTareas() {
        cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void insertarFinal(Tarea dato) {
        NodoTarea nuevo = new NodoTarea(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        NodoTarea actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }

    public Tarea buscar(int codigo) {
        NodoTarea actual = cabeza;
        while (actual != null) {
            if (actual.dato.codigo == codigo) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminar(int codigo) {
        if (cabeza == null) {
            return false;
        }
        if (cabeza.dato.codigo == codigo) {
            cabeza = cabeza.siguiente;
            return true;
        }
        NodoTarea actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.dato.codigo != codigo) {
            actual = actual.siguiente;
        }
        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
            return true;
        }
        return false;
    }

    public void ordenarPorPrioridad() {
        if (cabeza == null) {
            return;
        }
        NodoTarea actual = cabeza;
        while (actual != null) {
            NodoTarea siguiente = actual.siguiente;
            while (siguiente != null) {
                if (actual.dato.prioridad > siguiente.dato.prioridad) {
                    Tarea temporal = actual.dato;
                    actual.dato = siguiente.dato;
                    siguiente.dato = temporal;
                }
                siguiente = siguiente.siguiente;
            }
            actual = actual.siguiente;
        }
    }

    public void ordenarPorFecha() {
        if (cabeza == null) {
            return;
        }
        NodoTarea actual = cabeza;
        while (actual != null) {
            NodoTarea siguiente = actual.siguiente;
            while (siguiente != null) {
                if (actual.dato.obtenerValorFecha() > siguiente.dato.obtenerValorFecha()) {
                    Tarea temporal = actual.dato;
                    actual.dato = siguiente.dato;
                    siguiente.dato = temporal;
                }
                siguiente = siguiente.siguiente;
            }
            actual = actual.siguiente;
        }
    }

    public void sincronizarColaPrioridad(PriorityQueue<Tarea> cola) {
        cola.clear();
        NodoTarea actual = cabeza;
        while (actual != null) {
            cola.add(actual.dato);
            actual = actual.siguiente;
        }
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        NodoTarea actual = cabeza;
        while (actual != null) {
            actual.dato.mostrar();
            actual = actual.siguiente;
        }
    }
}
