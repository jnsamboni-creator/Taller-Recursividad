package Recursividad;

public class PotenciaRecursivoMain {

    public static void main(String[] args) {
        
        int base = 2;
        int exponente = 6;

        PotenciaRecursivo numeroPotencia = new PotenciaRecursivo();
        int resultado = numeroPotencia.calcularPotencia(base, exponente);

        System.out.println("Base: " + base + ", Exponente: " + exponente + " y el resultado de la potencia es: " + resultado);
    }
    
}
