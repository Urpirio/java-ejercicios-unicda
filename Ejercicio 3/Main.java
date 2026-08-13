import java.time.LocalDate;

public class Main {
  private static class Maniferos {
    String Nombre;
    String Raza;
    LocalDate Fecha_Nacimiento;
    Integer Peso;

    void comer(String comida) {

    }

    void comunicarse(String sonido) {

    }

  }

  static class Perro extends Maniferos {
    LocalDate Lugar_Nacimiento;
  }

  static class Gato extends Maniferos {
    Integer Altura_Salto;

  }

  public static void main(String[] args) {

    Perro DokiPerro = new Perro();

    DokiPerro.Fecha_Nacimiento = LocalDate.now();
    DokiPerro.Lugar_Nacimiento = LocalDate.now();
    DokiPerro.Nombre = "Mr Doki";
    DokiPerro.Peso = 89;
    DokiPerro.Raza = "Guebero";

    DokiPerro.comunicarse("Guau Guau");
    DokiPerro.comer("Arroz");

    Gato KitiGato = new Gato();
    KitiGato.Altura_Salto = 50;
    KitiGato.Peso = 50;
    KitiGato.Raza = "Rayado";
    KitiGato.Nombre = "mis Kiti";
    KitiGato.Fecha_Nacimiento = LocalDate.now();

    System.out.println(
        "Perro:{ Fecha_Nacimiento: " + DokiPerro.Fecha_Nacimiento + "," + " Lugar_Nacimiento: "
            + DokiPerro.Lugar_Nacimiento + ","
            + " Nombre: " + DokiPerro.Nombre);

    System.out.println(
        "Gato:{ Fecha_Nacimiento: " + KitiGato.Fecha_Nacimiento + "," + " Altura_Salto: " + KitiGato.Altura_Salto + ","
            + " Nombre: "
            + KitiGato.Nombre + "," + "Raza: " + KitiGato.Raza);

  }
}