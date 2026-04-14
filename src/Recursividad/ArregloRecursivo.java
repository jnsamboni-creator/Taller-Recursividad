package Recursividad;

public class ArregloRecursivo {
    
    public int sumarArreglo(int[] arreglo, int numero) {
        if (numero == 0) {
            return 0;
        }
        return arreglo[numero - 1] + sumarArreglo(arreglo, numero - 1);
    }
}
