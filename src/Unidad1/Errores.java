package Unidad1;

import java.util.Scanner;
public class Errores {
    
    //Métodos utilizados.
    public static double calcularErrorRelativoPorcentual (double errorRelativo){
        double errorRP=0;
        errorRP=errorRelativo*100;
        return errorRP;
    }
    
    public static double calcularErrorRelativo(double valorAbs, double vR){
        double errorR=0;
        errorR = (valorAbs/vR);
        return errorR;
    }
    
    public static double calcularErrorAbs(double vR, double vA){
        //Método que calcula el error absoluto.
        double error=0;
        error=Math.abs((vA-vR));
        return error;
    }
    
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        double valorReal, valorAprox, errorRelativo=0, errorAbs=0, errorRelativoP=0;
        System.out.print("Ingresar el valor verdadero: ");
        valorReal=sc.nextDouble();
        System.out.print("Ingresar el valor aproximado: ");
        valorAprox=sc.nextDouble();
        errorAbs=calcularErrorAbs(valorReal, valorAprox);
        errorRelativo=calcularErrorRelativo(errorAbs, valorReal);
        errorRelativoP=calcularErrorRelativoPorcentual(errorRelativo);
        
        /*MOSTRAR RESULTADOS*/
        System.out.println("---ERRORES COMETIDOS---");
        System.out.println("ERROR ABSOLUTO: "+ errorAbs);
        System.out.println("ERROR RELATIVO: "+ errorRelativo);
        System.out.println("ERROR RELATIVO PORCENTUAL: "+errorRelativoP+"%");
        
    }
}
