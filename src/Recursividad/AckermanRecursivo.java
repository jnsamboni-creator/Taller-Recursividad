package Recursividad;

public class AckermanRecursivo {

    public int calcularAckermann(int m, int n) {
        if (m == 0) {
            return n + 1;
        }
        if (m > 0 && n == 0) {
            return calcularAckermann(m - 1, 1);
        }
        return calcularAckermann(m - 1, calcularAckermann(m, n - 1));
    }
    
}
