package Recursividad;

public class FibonacciRecursivo {

     public int calcularFibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        return calcularFibonacci(n - 1) + calcularFibonacci(n - 2);
    }
    
}
