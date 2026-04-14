package Recursividad;
import java.util.Arrays;

public class ArregloMain {

    public static void main(String[] args) {
        
        int[] arreglo = {1,2,3,4,5};

        ArregloRecursivo sumaElementos = new ArregloRecursivo();
        int resultado = sumaElementos.sumarArreglo(arreglo, arreglo.length);

        System.out.println("Arreglo: " + Arrays.toString(arreglo) + ", la suma del arreglo es: " + resultado);
    }
    
}
