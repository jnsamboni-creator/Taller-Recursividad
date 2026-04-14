package Recursividad;

public class SumaDigitosMain {
    
    public static void main(String[] args) {
        
        int numero = 456;

        SumaDigitosRecursivo sumaDigitos = new SumaDigitosRecursivo();
        int resultado = sumaDigitos.sumarDigitos(numero);

        System.out.println("El número es: " + numero + ", la suma de los digitos es: " + resultado);
    }
}
