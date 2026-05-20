package PGENERICIDAD;

public class MAINGenericidad {

    public static void main(String[] args) {
        //wrappers  -> 
        //Integer, String, Double,Character
        /*CLASEGENERICA<Double> cgen=new CLASEGENERICA<Double>(15.8);
        cgen.Mostrar();*/
        GATO g1=new GATO("juan", "angora");
        GATO g2=new GATO("jose", "egipcion");
        GATO g3=new GATO("juan", "siames");
        
        //GATO[] gatitos={g1,g2,g3};
        
        //CREANDO PERSONAS
        PERSONA p=new PERSONA("juan", "784512LP", 50);
        PERSONA p1=new PERSONA("maria", "78415LP", 30);
        
        
        
        
        CAJADINAMICA<PERSONA> gt=new CAJADINAMICA<PERSONA>();
        gt.insertar(p1);
        gt.insertar(p);
        
        /*gt.insertar(g3);
        gt.insertar(g2);
        gt.insertar(g1);*/
        System.out.println(gt);
        
        
        
        
        
        
        
        
        
        //PERSONA[] personas={p,p1};
        
        //creando caja
        /*CAJA<PERSONA>cgatos=new CAJA<PERSONA>(personas);
        cgatos.mostrar();*/
                
    }
    
}
