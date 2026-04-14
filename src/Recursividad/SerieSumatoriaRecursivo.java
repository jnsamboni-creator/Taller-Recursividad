package Recursividad;

public class SerieSumatoriaRecursivo {

    public double calcularSerie(int numero){
        if (numero == 1) {
            return 1;
        }
        return (1.0 / numero) + calcularSerie(numero - 1);
    }
    

}
