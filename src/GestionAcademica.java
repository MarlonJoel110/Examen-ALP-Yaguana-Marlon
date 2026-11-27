import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestionAcademica {
    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        estudiantes = new ArrayList<>();
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public boolean codigoExiste(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public boolean registrarEstudiante(String codigo, String nombre, int n1, int n2, int n3) {
        if (codigo == null || codigo.trim().isEmpty() || codigo.contains(";")) return false;
        if (nombre == null || nombre.trim().isEmpty() || nombre.contains(";")) return false;
        if (codigoExiste(codigo)) return false;
        if (n1 < 0 || n1 > 20 || n2 < 0 || n2 > 20 || n3 < 0 || n3 > 20) return false;

        int[] notas = {n1, n2, n3};
        estudiantes.add(new Estudiante(codigo.trim(), nombre.trim(), notas));
        return true;
    }

    public Estudiante buscarPorCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return e;
            }
        }
        return null;
    }

    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (Estudiante e : estudiantes) {
            System.out.println(e);
        }
    }

    public void generarReporte() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados. No se puede generar el reporte.");
            return;
        }

        int total = estudiantes.size();
        int aprobados = 0;
        double sumaPromedios = 0;
        Estudiante mejor = estudiantes.get(0);
        Estudiante peor = estudiantes.get(0);

        for (Estudiante e : estudiantes) {
            double prom = e.calcularPromedio();
            sumaPromedios += prom;
            if (prom >= 14) aprobados++;
            if (prom > mejor.calcularPromedio()) mejor = e;
            if (prom < peor.calcularPromedio()) peor = e;
        }

        double promedioGeneral = sumaPromedios / total;
        double porcentajeAprobados = (aprobados * 100.0) / total;

        System.out.println("========== REPORTE ACADÉMICO ==========");
        System.out.println("Total de estudiantes: " + total);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + (total - aprobados));
        System.out.printf("Promedio general del curso: %.2f%n", promedioGeneral);
        System.out.printf("Porcentaje de aprobados: %.2f%%%n", porcentajeAprobados);
        System.out.println("Estudiante con promedio más alto: " + mejor.getCodigo() + " - " + mejor.getNombre() +
                " (" + String.format("%.2f", mejor.calcularPromedio()) + ")");
        System.out.println("Estudiante con promedio más bajo: " + peor.getCodigo() + " - " + peor.getNombre() +
                " (" + String.format("%.2f", peor.calcularPromedio()) + ")");

        System.out.println("\nEstudiantes con promedio inferior al promedio general:");
        boolean hayInferiores = false;
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < promedioGeneral) {
                System.out.println("  " + e.getCodigo() + " - " + e.getNombre() +
                        " (" + String.format("%.2f", e.calcularPromedio()) + ")");
                hayInferiores = true;
            }
        }
        if (!hayInferiores) {
            System.out.println("  Ninguno");
        }

        System.out.println("\nListado ordenado de mayor a menor promedio:");
        ArrayList<Estudiante> ordenados = new ArrayList<>(estudiantes);
        Collections.sort(ordenados, new Comparator<Estudiante>() {
            @Override
            public int compare(Estudiante a, Estudiante b) {
                return Double.compare(b.calcularPromedio(), a.calcularPromedio());
            }
        });
        for (Estudiante e : ordenados) {
            System.out.println("  " + e.getCodigo() + " - " + e.getNombre() +
                    " → " + String.format("%.2f", e.calcularPromedio()));
        }
        System.out.println("========================================");
    }
}