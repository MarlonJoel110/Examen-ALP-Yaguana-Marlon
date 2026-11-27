import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionAcademica gestion = new GestionAcademica();

        gestion.getEstudiantes().addAll(GestorArchivos.cargar());

        int opcion;
        do {
            System.out.println("=====================================");
            System.out.println("        SISTEMA AULALOGIC");
            System.out.println("=====================================");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Generar reporte academico");
            System.out.println("5. Guardar registros");
            System.out.println("6. Salir");
            System.out.println("=====================================");
            System.out.print("Seleccione una opcion: ");

            while (!sc.hasNextInt()) {
                System.out.print("Opción inválida. Ingrese un número: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrar(sc, gestion);
                    break;
                case 2:
                    gestion.listarEstudiantes();
                    break;
                case 3:
                    System.out.print("Ingrese código del estudiante: ");
                    String codBuscar = sc.nextLine().trim();
                    Estudiante encontrado = gestion.buscarPorCodigo(codBuscar);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Estudiante no encontrado.");
                    }
                    break;
                case 4:
                    gestion.generarReporte();
                    break;
                case 5:
                    GestorArchivos.guardar(gestion.getEstudiantes());
                    break;
                case 6:
                    GestorArchivos.guardar(gestion.getEstudiantes());
                    System.out.println("Registros guardados. Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción incorrecta. Intente de nuevo.");
            }
            System.out.println();
        } while (opcion != 6);

        sc.close();
    }

    private static void registrar(Scanner sc, GestionAcademica gestion) {
        System.out.print("Código del estudiante: ");
        String codigo = sc.nextLine().trim();

        if (gestion.codigoExiste(codigo)) {
            System.out.println("Error: El código ya existe.");
            return;
        }

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine().trim();

        int n1 = pedirNota(sc, "Calificación 1: ");
        int n2 = pedirNota(sc, "Calificación 2: ");
        int n3 = pedirNota(sc, "Calificación 3: ");

        if (gestion.registrarEstudiante(codigo, nombre, n1, n2, n3)) {
            System.out.println("Estudiante registrado correctamente.");
        } else {
            System.out.println("Error al registrar. Verifique que código y nombre no estén vacíos ni contengan punto y coma.");
        }
    }

    private static int pedirNota(Scanner sc, String mensaje) {
        int nota;
        do {
            System.out.print(mensaje);
            while (!sc.hasNextInt()) {
                System.out.print("Debe ingresar un número entero: ");
                sc.next();
            }
            nota = sc.nextInt();
            sc.nextLine();
            if (nota < 0 || nota > 20) {
                System.out.println("La calificación debe estar entre 0 y 20.");
            }
        } while (nota < 0 || nota > 20);
        return nota;
    }
}