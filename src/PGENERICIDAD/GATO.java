package PGENERICIDAD;

public class GATO {
   private String nombre,raza;

    public GATO() {
    }

    public GATO(String nombre, String raza) {
        this.nombre = nombre;
        this.raza = raza;
    }
    @Override
    public String toString() {
        return "Nombre: "+nombre+"\nRaza: "+raza;
    }
    
}
