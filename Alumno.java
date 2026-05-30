public class Alumno {
    private final int carnet;
    private final String nombre;
    private final String codigoCurso;
    private final String seccion;
    private final double nota;

    public Alumno(int carnet, String nombre, String codigoCurso, String seccion, double nota) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.codigoCurso = codigoCurso;
        this.seccion = seccion;
        this.nota = nota;
    }

    public int getCarnet() { return carnet; }
    public String getNombre() { return nombre; }
    public String getCodigoCurso() { return codigoCurso; }
    public String getSeccion() { return seccion; }
    public double getNota() { return nota; }

    @Override
    public String toString() {
        return carnet + ", " + nombre + ", " + codigoCurso + ", " + seccion + ", " + nota;
    }
}