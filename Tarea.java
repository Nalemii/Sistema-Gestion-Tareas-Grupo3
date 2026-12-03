package proyecto.pkgfinal.grupo.pkg3;

public class Tarea {
    int codigo;
    String descripcion;
    int prioridad;
    String fecha;
    String estado;

    public Tarea(int codigo, String descripcion, int prioridad, String fecha) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fecha = fecha;
        this.estado = "Pendiente";
    }

    public String obtenerNombrePrioridad() {
        if (prioridad == 1) {
            return "Alta";
        } else if (prioridad == 2) {
            return "Media";
        } else {
            return "Baja";
        }
    }

    public int obtenerValorFecha() {
        String[] partes = fecha.replace("-", "/").split("/");
        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int anio = Integer.parseInt(partes[2]);
        return anio * 10000 + mes * 100 + dia;
    }

    public void mostrar() {
        System.out.println(
            "Codigo: " + codigo +
            " | Tarea: " + descripcion +
            " | Prioridad: " + obtenerNombrePrioridad() + " (" + prioridad + ")" +
            " | Fecha: " + fecha +
            " | Estado: " + estado
        );
    }
}
