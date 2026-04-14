package Recursividad;

public class DivisionEnteraMain {

    public static void main(String[] args) {
        
        int numero1 = 10;
        int numero2 = 2;

        DivisionEnteraRecursivo numeroDividido = new DivisionEnteraRecursivo();
        int resultado = numeroDividido.dividir(numero1, numero2);

        System.out.println("Dividendo: " + numero1 + ", Divisor: " + numero2 + ", el cociente es: " + resultado);
    }
    
    
}
