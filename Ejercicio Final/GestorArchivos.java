import java.io.*;
import java.util.*;

public class GestorArchivos {

    static final String DIRECTORIO = "datos";

    public static void guardar(Estudiante e) throws IOException {
        new File(DIRECTORIO).mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaArchivo(e.getCurso(), e.getMes()), true))) {
            pw.println(e.toFileString());
        }
    }

    public static List<Estudiante> cargar(String curso, String mes) throws IOException {
        List<Estudiante> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo(curso, mes));
        if (!archivo.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (!linea.isEmpty()) {
                    try {
                        lista.add(Estudiante.fromFileString(linea));
                    } catch (Exception ignorada) {}
                }
            }
        }
        lista.sort(Comparator.comparing(Estudiante::getApellido));
        return lista;
    }

    /**
     * Devuelve pares [curso, mes] de todos los archivos .TXT existentes.
     */
    public static List<String[]> listarDisponibles() {
        List<String[]> resultado = new ArrayList<>();
        File dir = new File(DIRECTORIO);
        if (!dir.isDirectory()) return resultado;

        File[] archivos = dir.listFiles(
            (d, nombre) -> nombre.startsWith("calificaciones_") && nombre.endsWith(".txt"));
        if (archivos == null) return resultado;

        for (File f : archivos) {
            String n = f.getName().replace("calificaciones_", "").replace(".txt", "");
            int sep = n.lastIndexOf("_");
            if (sep > 0) {
                resultado.add(new String[]{ n.substring(0, sep), n.substring(sep + 1) });
            }
        }
        resultado.sort(Comparator.comparing((String[] a) -> a[0]).thenComparing(a -> a[1]));
        return resultado;
    }

    private static String rutaArchivo(String curso, String mes) {
        return DIRECTORIO + File.separator + "calificaciones_" + curso + "_" + mes + ".txt";
    }
}
