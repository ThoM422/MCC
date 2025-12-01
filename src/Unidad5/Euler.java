package Unidad5;
import java.util.Scanner;

/**
 *
 * @author Thomas
 */


public class Euler {
    
    public static double [] calcularEuler(double h, double xi, double yi, int n){
        //Método que calcula Euler.
        double arrY[];
        int i;
        arrY=new double[n+1];
        arrY[0]=yi;
        for (i=0; i<n; i++) {
            double x_actual=xi+(i*h);
            arrY[i+1]=arrY[i]+(h*funcionDerivada(x_actual, arrY[i]));
        }
        return arrY;
    }
    
    public static double funcionDerivada(double xi, double yi){
        //Método que permite ingresar manualmente la derivada.
        return (-0.0462*(yi-20)); //Ejemplo de un ejercicio del TP.
    }
    public static void mostrarResultados(double arrY[], double x0, double h){
        //Método que muestra los resultados obtenidos.
        int i, longArr=arrY.length-1;
        for (i=0;i<=longArr;i++) {
            double x_actual=x0+(i*h);
            System.out.printf("x%d: %.4f \t y%d: %.6f \n", i, x_actual, i, arrY[i]);
        }
    }
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);
        double h, x0, y0, a, b;
        double resultados[];
        int n;
        //-----------------------------------------------
        System.out.println("--- Intervalo [a,b] ---");
        System.out.print("Valor de 'a': ");
        a=sc.nextDouble();
        //a=x0 por definición.
        System.out.print("Valor de 'b': ");
        b=sc.nextDouble();
        System.out.print("Ingrsar el valor de 'h': ");
        h=sc.nextDouble();
        //-----------------------------------------------
        System.out.println("--- Valor inicial ---");
        System.out.print("Ingresar el valor de f(a): ");
        y0=sc.nextDouble();
        n=(int)Math.round((b-a)/h);
        resultados=calcularEuler(h,a,y0,n);
        mostrarResultados(resultados, a, h);
    }
}
