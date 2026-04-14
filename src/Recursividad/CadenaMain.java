package Recursividad;

public class CadenaMain {

    public static void main(String[] args) {
        
        String texto = "Hola profe Manuel :D";

        CadenaRecursivo cadenaCopiada = new CadenaRecursivo();
        String copia = cadenaCopiada.copiarCadena(texto);

        System.out.println("Cadena copiada: " + copia);
    }
    
    
}
