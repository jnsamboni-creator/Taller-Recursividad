package Recursividad;

public class SumaDigitosRecursivo {
    
    public int sumarDigitos( int numero) {
        if (numero == 0) {

            return 0;
        }
        return (numero % 10 ) + sumarDigitos(numero / 10);

    }
}
