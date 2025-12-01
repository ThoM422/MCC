package Unidad4;
import java.util.Scanner;
/**
 *
 * @author hp_ok
 */
public class MetodoTrapecio {
     private static double calcularTamañoRectangulo(double a, double b, int m) {
        //MÃ©todo reutilizable para calcular "h" y "k".
        double z;
        z=(b-a)/m;
        return z;
    }
    
    public static double calcularFuncion(double x, double y){
        //Este mÃ©todo se modifica manualmente con la funciÃ³n a trabajar para que luego el algoritmo calcule todo.
        
        return ((Math.pow(x,2))+(Math.pow(y, 2)));
    }
    
    public static double calcularIntegralFila1D(double a, double b, int m, double y_j, double h) {
        double suma = 0.0, valorFinal=0.0;
        
        //Sumar los bordes: f(x_0, y_j) y f(x_m, y_j)
        suma += calcularFuncion(a, y_j); 
        suma += calcularFuncion(b, y_j);

        //Sumar los puntos medios: El bucle va desde i=1 HASTA m-1
        for (int i = 1; i < m; i++) {
            double xi = a + (i * h);
                suma += 2 * calcularFuncion(xi, y_j);
        }
        valorFinal=(h / 2.0) * suma;
        return valorFinal;
    }   
    public static void main(String[] args) {
        // Algoritmo principal.
        /*DeclaraciÃ³n de variables*/
        Scanner sc=new Scanner(System.in);
        int m,n;
        double a,b,c,d,h,k, sumaTotal=0, aprox;
        /*MenÃº para ingresar los datos minimos.*/
        System.out.println("---INGRESAR REGIÃ“N [a,b][c,d]---");
        System.out.print("Ingresar valor 'a': ");
        a=sc.nextDouble();
        System.out.print("Ingresar valor 'b': ");
        b=sc.nextDouble();
        System.out.print("Ingresar valor 'c': ");
        c=sc.nextDouble();
        System.out.print("Ingresar valor 'd': ");
        d=sc.nextDouble();
        System.out.println("--------------------------------");
        System.out.println("INGRESAR LA CANTIDAD DE SUBINTRVALOS");
        System.out.print("Valor de x: ");
        m=sc.nextInt();
        System.out.print("Valor de y: ");
        n=sc.nextInt();
        h = calcularTamañoRectangulo(a, b, m);
        k = calcularTamañoRectangulo(c, d, n);
    
        double[] vector_I = new double[n + 1];
        // El bucle DEBE ir hasta j <= n
        for (int j = 0; j <= n; j++) { 
            double yj = c + (j * k);
            vector_I[j] = calcularIntegralFila1D(a, b, m, yj, h);
        }
        sumaTotal = vector_I[0] + vector_I[n]; 
        // El bucle DEBE ir de 1 a n-1
        for (int j = 1; j < n; j++) { 
            sumaTotal += (2 * vector_I[j]);                             
        }
        aprox = (k / 2.0) * sumaTotal;
        System.out.println("La aproximación de la integral es: "+aprox+" unidades cúbicas.");
        sc.close();
    }
}


