package Recursividad;

public class AckermanMain {

    public static void main(String[] args) {
        
        int m = 2;
        int n = 2;

        AckermanRecursivo numeroAckerman = new AckermanRecursivo();
        int resultado = numeroAckerman.calcularAckermann(m, n);

        System.out.println("Datos: m = " + m + ", n = " + n + ", elresultado es: " + resultado);
    }
    
}
