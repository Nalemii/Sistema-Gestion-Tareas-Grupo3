package proyecto.pkgfinal.grupo.pkg3;

public class NodoTarea {
    Tarea dato;
    NodoTarea siguiente;

    public NodoTarea(Tarea dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
