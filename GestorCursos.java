import java.util.HashMap;
import java.util.Map;

public class GestorCursos {
    private final Map<String, ListaEnlazadaOrdenada> listasPorNombre;
    private final Map<String, ListaEnlazadaOrdenada> listasPorCarnet;

    public GestorCursos() {
        listasPorNombre = new HashMap<>();
        listasPorCarnet = new HashMap<>();
    }

    private String clave(String codigoCurso, String seccion) {
        return codigoCurso + "|" + seccion;
    }

    public void agregarAlumno(Alumno alumno) {
        String c = clave(alumno.getCodigoCurso(), alumno.getSeccion());
        
        listasPorNombre.putIfAbsent(c, new ListaEnlazadaOrdenada("nombre"));
        listasPorNombre.get(c).insertar(alumno);
        
        listasPorCarnet.putIfAbsent(c, new ListaEnlazadaOrdenada("carnet"));
        listasPorCarnet.get(c).insertar(alumno);
    }

    public void mostrarPorNombre() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados.");
            return;
        }
        for (String clave : listasPorNombre.keySet()) {
            String[] partes = clave.split("\\|");
            System.out.println("\n=== Curso " + partes[0] + ", Sección " + partes[1] + " ===");
            listasPorNombre.get(clave).imprimir();
        }
    }

    public void mostrarPorCarnet() {
        if (listasPorCarnet.isEmpty()) {
            System.out.println("No hay datos cargados.");
            return;
        }
        for (String clave : listasPorCarnet.keySet()) {
            String[] partes = clave.split("\\|");
            System.out.println("\n=== Curso " + partes[0] + ", Sección " + partes[1] + " ===");
            listasPorCarnet.get(clave).imprimir();
        }
    }

    public ListaEnlazadaOrdenada getListaGlobalPorNota() {
        ListaEnlazadaOrdenada listaNota = new ListaEnlazadaOrdenada("notaDesc");
        for (ListaEnlazadaOrdenada lista : listasPorNombre.values()) {
            Nodo actual = lista.getCabeza();
            while (actual != null) {
                listaNota.insertar(actual.alumno);
                actual = actual.siguiente;
            }
        }
        return listaNota;
    }

    public void mostrarNotasExtremasPorSeccion() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados.");
            return;
        }
        for (String clave : listasPorNombre.keySet()) {
            String[] partes = clave.split("\\|");
            ListaEnlazadaOrdenada lista = listasPorNombre.get(clave);
            System.out.println("\n=== Curso " + partes[0] + ", Sección " + partes[1] + " ===");
            System.out.println("Nota más alta: " + lista.getNotaMax());
            System.out.println("Nota más baja: " + lista.getNotaMin());
        }
    }

    public void mostrarPromedioPorSeccion() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados.");
            return;
        }
        for (String clave : listasPorNombre.keySet()) {
            String[] partes = clave.split("\\|");
            ListaEnlazadaOrdenada lista = listasPorNombre.get(clave);
            double promedio = lista.getPromedio();
            System.out.printf("Curso %s, Sección %s - Promedio: %.2f%n", 
                            partes[0], partes[1], promedio);
        }
    }

    public ListaEnlazadaOrdenada getListaPorNombre(String curso, String seccion) {
        return listasPorNombre.get(clave(curso, seccion));
    }
}