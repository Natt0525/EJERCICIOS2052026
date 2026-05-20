/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PGENERICIDAD;

public class CAJA <T> {
    private T valores[];

    public CAJA() {
    }

    public CAJA(T[] valores) {
        this.valores = valores;
    }
    public int devolver()
    {
        return 0;
    }
    public void mostrar()
    {
        for (int i=0;i<valores.length;i++)
        {
            System.out.println(valores[i]);
        }
    }
    
}
