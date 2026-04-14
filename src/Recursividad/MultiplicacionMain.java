package Recursividad;

public class MultiplicacionMain {

    public static void main(String[] args) {
        
        int numEntero1 = 4;
        int numEntero2 = 3;

        MultiplicacionRecursivo multiplicacionNumero = new MultiplicacionRecursivo();
        int resultado = multiplicacionNumero.multiplicar(numEntero1, numEntero2);

        System.out.println("Numero 1: " + numEntero1 + ", Número 2: " + numEntero2 + ", la multiplicación es: " + resultado);
    }
    
}
