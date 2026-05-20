package PGENERICIDAD;

import java.util.ArrayList;

public class CAJADINAMICA <T>{
    private ArrayList<T> cajita;

    public CAJADINAMICA() {
        cajita=new ArrayList<T>();
    }
    public void insertar(T elem)
    {
        cajita.add(elem);
    }

    @Override
    public String toString() {
        return "cajita [elemto="+cajita+"]";
    }
    
    
    
}
