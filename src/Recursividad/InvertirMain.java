package Recursividad;

public class InvertirMain {

    public static void main(String[] args) {
        
        int numero = 123;

        InvertirRecursivo numeroInvertido = new InvertirRecursivo();
        int resultado = numeroInvertido.invertirNumero(numero, 0);


        System.out.println("El número es: " + numero);
        System.out.println("Número invertido: " + resultado);


    }
    
}

