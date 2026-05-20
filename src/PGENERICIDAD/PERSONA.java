package PGENERICIDAD;

public class PERSONA {
    private String nombre,ci;
    private int edad;

    public PERSONA() {
    }

    public PERSONA(String nombre, String ci, int edad) {
        this.nombre = nombre;
        this.ci = ci;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Nombre: "+nombre+"\nCi: "+ci+"\nEdad: "+edad;
    }
    
}
