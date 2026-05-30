// Archivo: Simulacion.java
public class Simulacion {
    public static void dibujarLista(String[] nodos) {
        System.out.println("\n=== SIMULACIÓN DE LISTA ENLAZADA ===");
        for (int i = 0; i < nodos.length; i++) {
            System.out.print("[ " + nodos[i] + " ]");
            if (i < nodos.length - 1) {
                System.out.print(" → ");
            }
        }
        System.out.println(" → NULL\n");
    }
}