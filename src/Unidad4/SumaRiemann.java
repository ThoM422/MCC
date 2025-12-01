package Unidad4;
import java.util.Scanner;
public class SumaRiemann {
    
    public static double calcularDiferencial(double a, double b, int m){
        //Módulo que se reutiliza para calcular "dX" y "dY".
        double d;
        d=(b-a)/m;
        return d;            
    }
    
    public static double calcularSuma(double a, double c,int m, int n,double dx, double dy){
        //Módulo que calcula la suma final.
        Scanner sc=new Scanner(System.in);
        double suma=0, valorEvaluado, coordX, coordY;
        for (int i=1; i<=m; i++) {
            coordX=a+(i*dx);
            for (int j=1; j<=n; j++) {
                coordY=c+(j*dy);
                System.out.print("Ingrese el valor de f("+coordX+","+coordY+"): ");
                valorEvaluado=sc.nextDouble();
                suma=suma+valorEvaluado;
            }
        }
        return suma;
    }
    
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);
        int m,n;
        double a,b,c,d,dA, dX, dY, sumaTotal=0, aprox;
        //--------------------------------------//
        System.out.println("Sabiendo que la región R se representa como: [a,b] x [c,d]");
        System.out.print("Ingresar el valor de a: ");
        a=sc.nextDouble();
        System.out.print("Ingresar el valor de b: ");
        b=sc.nextDouble();
        System.out.print("Ingresar el valor de c: ");
        c=sc.nextDouble();
        System.out.print("Ingresar el valor de d: ");
        d=sc.nextDouble();
        System.out.println("//--------------------------------------//");
        System.out.print("Ingresar la cantidad de subintervalos de 'x': ");
        m=sc.nextInt();
        System.out.print("Ingresar la cantidad de subintervalos de 'y': ");
        n=sc.nextInt();
        System.out.println("//--------------------------------------//");
        dX=calcularDiferencial(a,b,m);
        dY=calcularDiferencial(c,d,n);
        dA=(dX*dY);
        System.out.println(dA);
        sumaTotal=calcularSuma(a,c,m,n,dX,dY);
        aprox=(sumaTotal*dA);
        System.out.println(sumaTotal);
        System.out.println("La aproximación del volumen de z=f(x,y) utilizando la suma de Riemann es de "+aprox+" unidades cúbicas.");
    }
}
