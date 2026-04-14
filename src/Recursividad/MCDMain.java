package Recursividad;

public class MCDMain {

    public static void main(String[] args) {
        
        int m = 48;
        int n = 18;

        MCDRecursivo numeroMCD = new MCDRecursivo();
        int resultado = numeroMCD.calcularMCD(m, n);

        System.out.println("Datos: m = " + m + ", n = " + n + " y el MCD es: " + resultado);
    }
    
}
