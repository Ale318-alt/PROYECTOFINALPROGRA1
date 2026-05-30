import java.util.ArrayList;

public class ListaEnlazadaOrdenada {
    private Nodo cabeza;
    private final String criterioOrden;

    public ListaEnlazadaOrdenada(String criterioOrden) {
        this.cabeza = null;
        this.criterioOrden = criterioOrden;
    }

    public void insertar(Alumno nuevo) {
        Nodo nuevoNodo = new Nodo(nuevo);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            Nodo anterior = null;
            while (actual != null && comparar(nuevo, actual.alumno) > 0) {
                anterior = actual;
                actual = actual.siguiente;
            }
            if (anterior == null) {
                nuevoNodo.siguiente = cabeza;
                cabeza = nuevoNodo;
            } else {
                anterior.siguiente = nuevoNodo;
                nuevoNodo.siguiente = actual;
            }
        }
    }

    private int comparar(Alumno a1, Alumno a2) {
        return switch (criterioOrden) {
            case "nombre" -> a1.getNombre().compareToIgnoreCase(a2.getNombre());
            case "carnet" -> Integer.compare(a1.getCarnet(), a2.getCarnet());
            case "notaDesc" -> Double.compare(a2.getNota(), a1.getNota());
            default -> 0;
        };
    }

    public void imprimir() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println(actual.alumno);
            actual = actual.siguiente;
        }
    }

    public Nodo getCabeza() { return cabeza; }

    public double getNotaMax() {
        if (cabeza == null) return -1;
        Nodo actual = cabeza;
        double max = actual.alumno.getNota();
        while (actual != null) {
            if (actual.alumno.getNota() > max) max = actual.alumno.getNota();
            actual = actual.siguiente;
        }
        return max;
    }

    public double getNotaMin() {
        if (cabeza == null) return -1;
        Nodo actual = cabeza;
        double min = actual.alumno.getNota();
        while (actual != null) {
            if (actual.alumno.getNota() < min) min = actual.alumno.getNota();
            actual = actual.siguiente;
        }
        return min;
    }

    public double getPromedio() {
        if (cabeza == null) return 0;
        double suma = 0;
        int count = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            suma += actual.alumno.getNota();
            count++;
            actual = actual.siguiente;
        }
        return suma / count;
    }

    public String[] getDatosParaSimulacion() {
        ArrayList<String> lista = new ArrayList<>();
        Nodo actual = cabeza;
        while (actual != null) {
            lista.add(actual.alumno.getNombre() + " (" + actual.alumno.getNota() + ")");
            actual = actual.siguiente;
        }
        return lista.toArray(new String[0]);
    }
}