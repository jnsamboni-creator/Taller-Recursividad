package Recursividad;
import java.util.Arrays;

public class MatrizMain {

    public static void main(String[] args) {
        
        int[][] matriz = {{1,2},{3,4}};

        MatrizRecursivo numeroMatriz = new MatrizRecursivo();
        int resultado = numeroMatriz.sumarMatriz(matriz, 1, 1);

        System.out.println("Matriz: " + Arrays.deepToString(matriz) + ", suma de la matriz: " + resultado);
    }
    
}
