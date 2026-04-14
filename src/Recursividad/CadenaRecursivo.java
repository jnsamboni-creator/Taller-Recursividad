package Recursividad;

public class CadenaRecursivo {

    public String copiarCadena(String texto) {
        if (texto.isEmpty()) {
            return "";
        }
        return texto.charAt(0) + copiarCadena(texto.substring(1));
    }
    
}
