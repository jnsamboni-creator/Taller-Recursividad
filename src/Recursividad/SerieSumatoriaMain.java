package Recursividad;

public class SerieSumatoriaMain {

    public static void main(String[] args) {
        
        int numero = 9;

        SerieSumatoriaRecursivo sumatoriaNumero = new SerieSumatoriaRecursivo();
        double resultado = sumatoriaNumero.calcularSerie(numero);

        System.out.println("Resultado de la sumatoria es: " + resultado);
    }
    
}
