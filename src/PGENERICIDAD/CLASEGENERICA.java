package PGENERICIDAD;

public class CLASEGENERICA <N>{
    //int , double
 //encapcular //tipodato //nombre
  /*  private String valor1;
    private int valor2;*/
 //encapsular //tipodato //valor
    private N valor;
    
    public CLASEGENERICA() {
    }
    
    public CLASEGENERICA(N variable)
    {
        valor=variable;
    }
    public void Mostrar()
    {
        System.out.println("el valor es: "+valor);
    }
    
}
