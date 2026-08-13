public class Estudiante {

    private String nombre;
    private String apellido;
    private String curso;
    private String mes;
    private int matematica;
    private int lengua;
    private int naturales;
    private int sociales;

    public Estudiante(String nombre, String apellido, String curso, String mes,
                      int matematica, int lengua, int naturales, int sociales) {
        this.nombre    = nombre;
        this.apellido  = apellido;
        this.curso     = curso;
        this.mes       = mes;
        this.matematica = matematica;
        this.lengua    = lengua;
        this.naturales = naturales;
        this.sociales  = sociales;
    }

    public double getPromedio() {
        int cantidad = 4;
        if (cantidad == 0) return 0.0; // evitar division por cero
        return (double)(matematica + lengua + naturales + sociales) / cantidad;
    }

    public String getLiteral() {
        double p = getPromedio();
        if (p >= 90) return "A";
        if (p >= 80) return "B";
        if (p >= 70) return "C";
        return "D";
    }

    public String toFileString() {
        return String.join("|",
            nombre, apellido, curso, mes,
            String.valueOf(matematica), String.valueOf(lengua),
            String.valueOf(naturales),  String.valueOf(sociales));
    }

    public static Estudiante fromFileString(String linea) {
        String[] p = linea.split("\\|");
        if (p.length != 8) throw new IllegalArgumentException("Linea invalida: " + linea);
        return new Estudiante(p[0], p[1], p[2], p[3],
            Integer.parseInt(p[4]), Integer.parseInt(p[5]),
            Integer.parseInt(p[6]), Integer.parseInt(p[7]));
    }

    public String getNombre()   { return nombre; }
    public String getApellido() { return apellido; }
    public String getCurso()    { return curso; }
    public String getMes()      { return mes; }
    public int getMatematica()  { return matematica; }
    public int getLengua()      { return lengua; }
    public int getNaturales()   { return naturales; }
    public int getSociales()    { return sociales; }
}
