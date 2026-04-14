package Recursividad;

public class FibonacciMain {

    public static void main(String[] args) {
        
        int limite = 15;

        FibonacciRecursivo numeroFibonacci = new FibonacciRecursivo();

        System.out.println("El limite de la serie Fibonacci es: " + limite);
        System.out.println("Secuencia Fibonacci: ");

        for (int i = 0; i < limite; i++) {

            System.out.print(numeroFibonacci.calcularFibonacci(i) + " ");
        }
    }
    
}
