public class Estudiante {
    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    public double calcularPromedio() {
        return (notas[0] + notas[1] + notas[2]) / 3.0;
    }

    public int obtenerNotaMaxima() {
        int max = notas[0];
        if (notas[1] > max) max = notas[1];
        if (notas[2] > max) max = notas[2];
        return max;
    }

    public int obtenerNotaMinima() {
        int min = notas[0];
        if (notas[1] < min) min = notas[1];
        if (notas[2] < min) min = notas[2];
        return min;
    }

    public String obtenerEstado() {
        return calcularPromedio() >= 14 ? "APROBADO" : "REPROBADO";
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre +
                " | Notas: " + notas[0] + ", " + notas[1] + ", " + notas[2] +
                " | Promedio: " + String.format("%.2f", calcularPromedio()) +
                " | Máx: " + obtenerNotaMaxima() +
                " | Mín: " + obtenerNotaMinima() +
                " | " + obtenerEstado();
    }
}