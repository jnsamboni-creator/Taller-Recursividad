package Recursividad;

public class InvertirRecursivo {

    public int invertirNumero(int numero, int resultadoParcial) {
        if (numero == 0){
            return resultadoParcial;
        }
        return invertirNumero(numero/10, resultadoParcial * 10 + numero % 10);
    }

    
}
