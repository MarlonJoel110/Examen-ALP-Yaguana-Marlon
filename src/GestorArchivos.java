import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {
    private static final String RUTA = "datos/estudiantes.txt";

    public static void guardar(ArrayList<Estudiante> lista) {
        try {
            File carpeta = new File("datos");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA));
            for (Estudiante e : lista) {
                int[] n = e.getNotas();
                bw.write(e.getCodigo() + ";" + e.getNombre() + ";" + n[0] + ";" + n[1] + ";" + n[2]);
                bw.newLine();
            }
            bw.close();
            System.out.println("Registros guardados correctamente en " + RUTA);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    public static ArrayList<Estudiante> cargar() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        File archivo = new File(RUTA);

        if (!archivo.exists()) {
            System.out.println("Archivo no encontrado. Se iniciará con lista vacía.");
            return lista;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    String codigo = partes[0];
                    String nombre = partes[1];
                    int n1 = Integer.parseInt(partes[2]);
                    int n2 = Integer.parseInt(partes[3]);
                    int n3 = Integer.parseInt(partes[4]);
                    int[] notas = {n1, n2, n3};
                    lista.add(new Estudiante(codigo, nombre, notas));
                }
            }
            br.close();
            System.out.println("Se cargaron " + lista.size() + " estudiantes desde el archivo.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return lista;
    }
}