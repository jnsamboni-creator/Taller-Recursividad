package Recursividad;

public class FactorialRecursivo{

    public static int calcularFactorial(int numero) {
        if (numero == 0) {
            return 1;
        }
        return numero * calcularFactorial(numero - 1);
        
    }
}
