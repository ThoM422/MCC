package Unidad4;
import java.util.Scanner;
/**
 *
 * @author hp_ok
 */
public class MetodoSimpson {
    public class Simpson {
     public static double calcularTamañoRectangulo(double x, double y, int z){
        //este método se encarga de calcular los valores de "h" y "k".
        double p;
        p=(y-x)/z;
        return p;
    }
    public static double calcularFuncion(double xi, double yi){
        //La función original se agrega de forma manual.
        return (Math.pow(xi,2)+Math.pow(yi, 2));
    }
    
    public static double calcularIntegralFila(double a, double b, int m, double y_j, double h) {
        //Método encargado de calcular la integral por fila.
        double suma = 0.0, valorF=0;
        suma += calcularFuncion(a, y_j); 
        suma += calcularFuncion(b, y_j);
        for (int i = 1; i < m; i++) {
            double xi=a+(i*h);
            if (i%2!=0) {
                suma += 4*calcularFuncion(xi, y_j);
            }else {
                suma += 2*calcularFuncion(xi, y_j);
            }
        }
        valorF=(h/3)*suma;
    
    return valorF;
}
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);
        int m,n;
        double vector_I[];
        double a,b,c,d,h,k,aprox,sumaT=0;
        System.out.println("---DETERMINAR LA REGIÓN [a,b]x[c,d]---");
        System.out.print("Ingresar el valor de a: ");
        a=sc.nextDouble();
        System.out.print("Ingresar el valor de b: ");
        b=sc.nextDouble();
        System.out.print("Ingresar el valor de c: ");
        c=sc.nextDouble();
        System.out.print("Ingresar el valor de d: ");
        d=sc.nextDouble();
        System.out.println("----------------------------------");
        System.out.print("Ingresar la subdivisión sobre el eje x: ");
        m=sc.nextInt();
        System.out.print("Ingresar la subdivisión sobre el eje y: ");
        n=sc.nextInt();
        while(m%2!=0 || n%2!=0){
            System.out.println("ERROR");
            System.out.println("Ingrese una nueva cantidad de subdivisiones: ");
            m=sc.nextInt();
            n=sc.nextInt();
        }
        System.out.println("----------------------------------");
        h=calcularTamañoRectangulo(a,b,m);
        k=calcularTamañoRectangulo(c,d,n);
        vector_I=new double [n+1];
        //Este bucle es importante ya que permite que yi se actualice.
        for (int j=0;j<=n; j++) {
            double yj=c+(j*k);    
            vector_I[j]=calcularIntegralFila(a,b,m,yj,h);
        }
        
        sumaT=vector_I[0]+vector_I[n];
        for (int j = 1; j < n; j++) {
            if (j % 2 != 0) {
                sumaT+=4*vector_I[j]; // Posiciones impares
            }else {
                sumaT+=2*vector_I[j]; // Posiciones pares
            }
        }
        aprox=(k/3)*sumaT;
        System.out.println("La aproximación de la integral doble por Simpson 1/3 es: "+aprox+" unidades cúbicas.");
    }
    }
}
