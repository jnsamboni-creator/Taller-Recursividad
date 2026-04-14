package Recursividad;

public class MatrizRecursivo {

    public int sumarMatriz(int[][] matriz, int fila, int columna) {
        if (fila < 0) {
            return 0;
        }
        if (columna < 0) {
            return sumarMatriz(matriz, fila - 1, matriz[0].length - 1);
        }
        return matriz[fila][columna] +
               sumarMatriz(matriz, fila, columna - 1);
    }
    
}
