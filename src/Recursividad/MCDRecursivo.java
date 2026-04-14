package Recursividad;

public class MCDRecursivo {

    public int calcularMCD(int m, int n) {
        if (n == 0) {
            return m;
        }
        return calcularMCD(n, m % n);
    }
    
}
