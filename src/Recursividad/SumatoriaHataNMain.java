package Recursividad;

public class SumatoriaHataNMain {

    public static void main(String[] args) {
        
        int numero = 8;

        SumatoriaHataNRecursivo numeroSumadoHastaN = new SumatoriaHataNRecursivo();
        int resultado = numeroSumadoHastaN.calcularSumatoria(numero);

        System.out.println("El número: " + numero + ", la sumatoria es: " + resultado);
    }
    
}
