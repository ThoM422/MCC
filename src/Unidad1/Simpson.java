package Unidad1;
import java.util.Scanner;

public class Simpson {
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
    // Suma los términos de índice impar: i = 1, 3, 5, ...
    private static double sumadorIndiceImpar(double arr[], int longArr) {
        double suma = 0;
        for (int i = 1; i < longArr - 1; i += 2) {
            suma += arr[i];
        }
        return suma;
    }

    // Suma los términos de índice par: i = 2, 4, 6, ...
    private static double sumadorIndicePar(double arr[], int longArr) {
        double suma = 0;
        for (int i = 2; i < longArr - 1; i += 2) {
            suma += arr[i];
        }
        return suma;
    }
    
    public static double simpson (double arr[], double h){
        int i, longArr=arr.length;
        double areaTotal, sumaImpares, sumaPares;
        sumaPares=sumadorIndicePar(arr, longArr);
        sumaImpares=sumadorIndiceImpar(arr, longArr);
        areaTotal=(h/3)*(arr[0]+arr[longArr-1]+(4*sumaImpares)+(2*sumaPares));
        return areaTotal;
        }

    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        int n;
        double h, area=0;
        double arr[];
        System.out.print("Ingresar la cantidad de elementos: ");
        n=sc.nextInt();
        while((n-1)%2!=0){
            System.out.print("Por favor, ingrese un número valido: ");
            n=sc.nextInt();
        }
        arr=new double [n];
        cargarArr(arr);
        System.out.print("Ingresar el valor 'h': ");
        h=sc.nextDouble();
        area=simpson(arr,h);
        System.out.println("El área aproximada es de "+area+" unidades cuadradas.");
    }
}


