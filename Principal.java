import java.io.*;
import java.util.Scanner;

public class Principal {
    private static String nombreArchivo = null;
    private static GestorCursos gestor = new GestorCursos();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║        MENÚ PRINCIPAL                  ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Establecer y visualizar archivo     ║");
            System.out.println("║ 2. Cargar datos a las listas           ║");
            System.out.println("║ 3. Ordenar por Nombre (A-Z)            ║");
            System.out.println("║ 4. Ordenar por Carnet (Ascendente)     ║");
            System.out.println("║ 5. Ordenar por Nota (Descendente)      ║");
            System.out.println("║ 6. Ver notas más alta y baja por curso ║");
            System.out.println("║ 7. Ver promedios por curso/sección     ║");
            System.out.println("║ 8. Salir                               ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> establecerYVisualizarArchivo(scanner);
                case 2 -> cargarDatos(scanner);
                case 3 -> {
                    if (gestor == null || nombreArchivo == null) 
                        System.out.println("Primero carga el archivo (opción 2)");
                    else 
                        gestor.mostrarPorNombre();
                }
                case 4 -> {
                    if (gestor == null || nombreArchivo == null) 
                        System.out.println("Primero carga el archivo (opción 2)");
                    else 
                        gestor.mostrarPorCarnet();
                }
                case 5 -> {
                    if (gestor == null || nombreArchivo == null) 
                        System.out.println("Primero carga el archivo (opción 2)");
                    else {
                        ListaEnlazadaOrdenada listaNotas = gestor.getListaGlobalPorNota();
                        System.out.println("\n=== NOTAS DESCENDENTES (Global) ===");
                        listaNotas.imprimir();
                        Simulacion.dibujarLista(listaNotas.getDatosParaSimulacion());
                    }
                }
                case 6 -> {
                    if (gestor == null || nombreArchivo == null) 
                        System.out.println(" Primero carga el archivo (opción 2)");
                    else 
                        gestor.mostrarNotasExtremasPorSeccion();
                }
                case 7 -> {
                    if (gestor == null || nombreArchivo == null) 
                        System.out.println(" Primero carga el archivo (opción 2)");
                    else 
                        gestor.mostrarPromedioPorSeccion();
                }
                case 8 -> System.out.println(" Saliendo del programa...");
                default -> System.out.println(" Opción inválida. Elija 1-8");
            }
        } while (opcion != 8);
        scanner.close();
    }

    private static void establecerYVisualizarArchivo(Scanner scanner) {
        System.out.print("Ingrese el nombre del archivo de datos: ");
        nombreArchivo = scanner.nextLine();
        File archivo = new File(nombreArchivo);
        
        if (!archivo.exists()) {
            System.out.println(" El archivo '" + nombreArchivo + "' no existe.");
            System.out.println(" Asegúrate de que el archivo esté en la misma carpeta que el programa.");
            nombreArchivo = null;
            return;
        }
        
        if (archivo.length() == 0) {
            System.out.println(" El archivo está vacío. Agrega datos primero.");
            nombreArchivo = null;
            return;
        }
        
        System.out.println("\n CONTENIDO DEL ARCHIVO:");
        System.out.println("═".repeat(50));
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numLinea = 1;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    System.out.println(numLinea + ". " + linea);
                    numLinea++;
                }
            }
        } catch (IOException e) {
            System.out.println(" Error al leer el archivo: " + e.getMessage());
        }
        System.out.println("═".repeat(50));
    }

    private static void cargarDatos(Scanner scanner) {
        if (nombreArchivo == null) {
            System.out.println(" Primero debe establecer el archivo (Opción 1)");
            return;
        }
        
        gestor = new GestorCursos();
        int contador = 0;
        int errores = 0;
        
        System.out.println("\n Cargando datos desde '" + nombreArchivo + "'...");
        
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                
                String[] partes = linea.split(",");
                if (partes.length != 5) {
                    System.out.println(" Formato incorrecto (se requieren 5 campos): " + linea);
                    errores++;
                    continue;
                }
                
                try {
                    int carnet = Integer.parseInt(partes[0].trim());
                    String nombre = partes[1].trim();
                    String codigoCurso = partes[2].trim();
                    String seccion = partes[3].trim();
                    double nota = Double.parseDouble(partes[4].trim());
                    
                    Alumno alumno = new Alumno(carnet, nombre, codigoCurso, seccion, nota);
                    gestor.agregarAlumno(alumno);
                    contador++;
                    
                    // Simulación cada 2 registros
                    if (contador % 2 == 0 && contador > 0) {
                        System.out.println("\n Simulación después de insertar " + contador + " registros:");
                        if (gestor.getListaPorNombre(codigoCurso, seccion) != null) {
                            Simulacion.dibujarLista(gestor.getListaPorNombre(codigoCurso, seccion).getDatosParaSimulacion());
                        }
                        System.out.print("⏎ Presione Enter para continuar...");
                        scanner.nextLine();
                    }
                } catch (NumberFormatException e) {
                    System.out.println(" Error numérico en: " + linea);
                    errores++;
                }
            }
            
            System.out.println("\n Carga completada:");
            System.out.println("   • Registros exitosos: " + contador);
            if (errores > 0) System.out.println("   • Registros con error: " + errores);
            
            if (contador > 0) {
                System.out.println("\n SIMULACIÓN FINAL - Lista de ejemplo (Curso 005, Sección A):");
                if (gestor.getListaPorNombre("005", "A") != null) {
                    Simulacion.dibujarLista(gestor.getListaPorNombre("005", "A").getDatosParaSimulacion());
                }
            }
            
        } catch (IOException e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
        }
    }
}