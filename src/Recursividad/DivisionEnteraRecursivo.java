package Recursividad;

public class DivisionEnteraRecursivo {
    
    public int dividir(int dividendo, int divisor) {
        if (dividendo < divisor) {
            return 0;
        }
        return 1 + dividir(dividendo - divisor, divisor);
    }
}
