package Recursividad;

public class SumatoriaHataNRecursivo {

    public int calcularSumatoria(int numero) {
        if (numero == 0) {
            return 0;
        }
        return numero + calcularSumatoria(numero - 1);
    }
    
}
