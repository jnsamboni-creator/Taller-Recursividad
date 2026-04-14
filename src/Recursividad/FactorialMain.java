package Recursividad;

public class FactorialMain {

    public static void main(String[] args) {
        
        int numero = 5;

        FactorialRecursivo numeroFactorial = new FactorialRecursivo();
        int resultado = numeroFactorial.calcularFactorial(numero);

        System.out.println("El factorial de " + numero + " es: " + resultado);


    }
    
}
