import java.io.*;
import java.util.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final String[] MESES = {
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    // ---------------------------------------------------------------
    // Punto de entrada
    // ---------------------------------------------------------------

    public static void main(String[] args) {
        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenu();
            int opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    registrar();
                    break;
                case 2:
                    reporte();
                    break;
                case 27:
                    System.out.println("\nHasta luego!");
                    ejecutando = false;
                    break;
                default:
                    System.out.println("\nOpcion no valida. Intente de nuevo.");
            }
        }
    }

    // ---------------------------------------------------------------
    // Menu principal
    // ---------------------------------------------------------------

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("      COLEGIO DIOS ES BUENO");
        System.out.println("    SISTEMA DE CALIFICACIONES");
        System.out.println("================================");
        System.out.println("  1- Registro de calificaciones");
        System.out.println("  2- Reporte calificaciones por mes");
        System.out.println("  3- Presione <ESC> para salir");
        System.out.println("=================================");
        System.out.print("Elija la opcion deseada y pulse <ENTER>: [ _ ] ");
    }

    /**
     * Lee la opcion del menu. Devuelve 1, 2 o 27 (salir).
     * Detecta ESC como primer caracter (byte 27) o la opcion "3".
     * Nunca lanza excepcion; devuelve -1 ante cualquier entrada invalida.
     */
    private static int leerOpcion() {
        try {
            if (!sc.hasNextLine()) return 27; // EOF = salir
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) return -1;
            // ESC en bruto (algunos terminales lo envian como primer byte)
            if ((int) linea.charAt(0) == 27) return 27;
            if (linea.equals("1")) return 1;
            if (linea.equals("2")) return 2;
            if (linea.equals("3")) return 27;
            return -1;
        } catch (Exception e) {
            return -1;
        }
    }

    // ---------------------------------------------------------------
    // Opcion 1: Registro de calificaciones
    // ---------------------------------------------------------------

    private static void registrar() {
        System.out.println("\n--- REGISTRO DE CALIFICACIONES ---");

        List<String[]> disponibles = GestorArchivos.listarDisponibles();
        String curso;
        String mes;

        if (!disponibles.isEmpty()) {
            System.out.println("Cursos/meses existentes:");
            for (int i = 0; i < disponibles.size(); i++) {
                System.out.printf("  %d- Curso: %-6s  Mes: %s%n",
                    i + 1, disponibles.get(i)[0], disponibles.get(i)[1]);
            }
            System.out.println("  0- Nuevo curso/mes");
            Integer sel = leerEntero("Seleccione (numero): ", 0, disponibles.size());
            if (sel == null) return;
            if (sel == 0) {
                curso = leerTexto("Ingrese el curso (ej. 1B): ");
                if (curso == null) return;
                mes = elegirMes();
                if (mes == null) return;
            } else {
                curso = disponibles.get(sel - 1)[0];
                mes   = disponibles.get(sel - 1)[1];
            }
        } else {
            curso = leerTexto("Ingrese el curso (ej. 1B): ");
            if (curso == null) return;
            mes = elegirMes();
            if (mes == null) return;
        }

        boolean continuar = true;
        while (continuar) {
            System.out.println();
            String nombre = leerTexto("  Nombre    : ");
            if (nombre == null) return;
            String apellido = leerTexto("  Apellido  : ");
            if (apellido == null) return;

            Integer mat = leerNota("  Matematica (0-100): ");
            if (mat == null) return;
            Integer len = leerNota("  Lengua     (0-100): ");
            if (len == null) return;
            Integer nat = leerNota("  Naturales  (0-100): ");
            if (nat == null) return;
            Integer soc = leerNota("  Sociales   (0-100): ");
            if (soc == null) return;

            Estudiante e = new Estudiante(nombre, apellido, curso, mes, mat, len, nat, soc);
            try {
                GestorArchivos.guardar(e);
                System.out.printf("  Guardado correctamente. Promedio: %.1f  Literal: %s%n",
                    e.getPromedio(), e.getLiteral());
            } catch (IOException ex) {
                System.out.println("  Error al guardar el registro: " + ex.getMessage());
            }

            continuar = confirmar("  Registrar otro estudiante? (S/N): ");
        }
    }

    // ---------------------------------------------------------------
    // Opcion 2: Reporte de calificaciones por mes
    // ---------------------------------------------------------------

    private static void reporte() {
        System.out.println("\n--- REPORTE DE CALIFICACIONES ---");

        List<String[]> disponibles = GestorArchivos.listarDisponibles();

        String curso;
        String mes;

        if (!disponibles.isEmpty()) {
            System.out.println("Archivos disponibles:");
            for (int i = 0; i < disponibles.size(); i++) {
                System.out.printf("  %d- Curso: %-6s  Mes: %s%n",
                    i + 1, disponibles.get(i)[0], disponibles.get(i)[1]);
            }
            System.out.println("  0- Ingresar curso y mes manualmente");

            Integer sel = leerEntero("Seleccione (numero): ", 0, disponibles.size());
            if (sel == null) return;

            if (sel == 0) {
                curso = leerTexto("  Curso: ");
                if (curso == null) return;
                mes = elegirMes();
                if (mes == null) return;
            } else {
                curso = disponibles.get(sel - 1)[0];
                mes   = disponibles.get(sel - 1)[1];
            }
        } else {
            System.out.println("No hay archivos registrados aun.");
            curso = leerTexto("Ingrese el curso de todas formas: ");
            if (curso == null) return;
            mes = elegirMes();
            if (mes == null) return;
        }

        try {
            List<Estudiante> lista = GestorArchivos.cargar(curso, mes);
            imprimirReporte(lista, curso, mes);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    private static void imprimirReporte(List<Estudiante> lista, String curso, String mes) {
        String linea80  = "=".repeat(84);
        String linea80b = "-".repeat(84);

        System.out.println();
        System.out.println("Colegio Dios es bueno.");
        System.out.println("Reporte de Calificaciones de " + mes);
        System.out.println("Curso: " + curso);
        System.out.println(linea80);
        System.out.printf("%-15s %-15s %10s %8s %10s %10s %9s %7s%n",
            "Nombre", "Apellido", "Matematica", "Lengua", "Naturales", "Sociales", "Promedio", "Literal");
        System.out.println(linea80);

        if (lista.isEmpty()) {
            System.out.println("  No hay estudiantes registrados para este curso y mes.");
        } else {
            for (Estudiante e : lista) {
                System.out.printf("%-15s %-15s %10d %8d %10d %10d %9.1f %7s%n",
                    e.getNombre(), e.getApellido(),
                    e.getMatematica(), e.getLengua(),
                    e.getNaturales(),  e.getSociales(),
                    e.getPromedio(),   e.getLiteral());
            }
        }

        System.out.println(linea80b);
        System.out.println("Total de estudiantes: " + lista.size());
    }

    // ---------------------------------------------------------------
    // Utilidades de entrada
    // ---------------------------------------------------------------

    private static String elegirMes() {
        System.out.println("Seleccione el mes:");
        for (int i = 0; i < MESES.length; i++) {
            System.out.printf("  %2d- %s%n", i + 1, MESES[i]);
        }
        Integer sel = leerEntero("Ingrese el numero del mes: ", 1, 12);
        return sel != null ? MESES[sel - 1] : null;
    }

    private static String leerTexto(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                if (!sc.hasNextLine()) return null;
                String s = sc.nextLine().trim();
                if (!s.isEmpty()) return s;
                System.out.println("  El campo no puede estar vacio.");
            } catch (Exception e) {
                return null;
            }
        }
    }

    private static Integer leerNota(String prompt) {
        return leerEntero(prompt, 0, 100);
    }

    private static Integer leerEntero(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                if (!sc.hasNextLine()) return null;
                String linea = sc.nextLine().trim();
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) return valor;
                System.out.printf("  Ingrese un valor entre %d y %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Valor invalido. Ingrese un numero.");
            } catch (Exception e) {
                return null;
            }
        }
    }

    private static boolean confirmar(String prompt) {
        System.out.print(prompt);
        try {
            if (!sc.hasNextLine()) return false;
            return sc.nextLine().trim().equalsIgnoreCase("S");
        } catch (Exception e) {
            return false;
        }
    }
}
