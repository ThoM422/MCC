package Unidad1;
import java.util.Scanner;

public class Trapecio {
    public static void cargarArr(double arr[]){
        Scanner sc=new Scanner(System.in);
        int i, longArr=arr.length;
        double valor;
        for (i=0;  i<longArr; i++) {
            System.out.print("Ingresar el valor en la posición: x"+i+" ");
            valor=sc.nextDouble();
            arr[i]=valor;
        }
    }
    private static double sumador(double arr[], int longArr){
        //Método privado que se encarga de sumar.
        double sumador=0;
        for (int i=1; i<(longArr-1); i++) {
            sumador=sumador+arr[i];
        }
        return sumador;
    }
    
    public static double trapecio (double arr[], double h){
        int i, longArr=arr.length;
        double areaTotal, suma;
        suma=sumador(arr, longArr);
        areaTotal=(h/2)*(arr[0]+arr[longArr-1]+2*(suma));
        return areaTotal;
        }

    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        int cantElementos;
        double h, area=0;
        double arr[];
        System.out.print("Ingresar la cantidad de elementos: ");
        cantElementos=sc.nextInt();
        arr=new double [cantElementos];
        cargarArr(arr);
        System.out.print("Ingresar el valor 'h': ");
        h=sc.nextDouble();
        area=trapecio(arr,h);
        System.out.println("El área aproximada es de "+area+" unidades cuadradas.");
    }
}


