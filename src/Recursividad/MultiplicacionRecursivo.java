package Recursividad;

public class MultiplicacionRecursivo {

    public int multiplicar(int numeroEntero1, int numeroEntero2) {
        if (numeroEntero2 == 0) {
            return 0;
        }
        return numeroEntero1 + multiplicar(numeroEntero1, numeroEntero2 - 1);
    }
    
}
