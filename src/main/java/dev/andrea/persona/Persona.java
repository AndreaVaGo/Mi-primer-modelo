package dev.andrea.persona;

public class Persona {

    // 1. Atributos: declara aquí las variables que necesita una Persona
    // (nombre, apellido, numeroDocumento, añoNacimiento, edad)
    private String nombre;
    private String apellido;
    private String numeroDocumento;
    private int anoNacimiento;
    private int edad;

    // 2. Constructor: recibe los datos y los guarda en los atributos
    public Persona(String nombre, String apellido, String numeroDocumento, int anoNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroDocumento = numeroDocumento;
        this.anoNacimiento = anoNacimiento;
        // la edad la calcularemos en el siguiente paso, de momento no la toques
    }

    // 3. Getter: el test solo necesita este de momento
    public String getNombre() {
        return nombre;
    }
}
