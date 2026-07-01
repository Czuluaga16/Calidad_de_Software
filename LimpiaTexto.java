import java.util.Scanner;

/**
 * Clase LimpiaTexto
 * 
 * Contiene la lógica para normalizar y limpiar cadenas de texto:
 * - Elimina espacios al inicio y final.
 * - Reemplaza múltiples espacios consecutivos por un único espacio.
 * - Elimina tabulaciones (\t) y saltos de línea (\r, \n).
 * - Convierte el texto a formato de Nombre Propio.
 */
public class LimpiaTexto {

    /**
     * Limpia y normaliza una cadena de texto según las reglas de la práctica.
     *
     * @param texto Cadena original.
     * @return Cadena normalizada.
     */
    public static String limpiar(String texto) {
        if (texto == null) {
            return null;
        }
        
        // 1. Reemplazar secuencias de escape literales (representadas como \t, \n, \r en texto) por espacios
        texto = texto.replace("\\t", " ")
                     .replace("\\n", " ")
                     .replace("\\r", " ");
        
        // 2. Reemplazar múltiples espacios en blanco y caracteres de escape reales (tab, saltos de línea) por un único espacio
        texto = texto.replaceAll("\\s+", " ");
        
        // 3. Eliminar espacios en blanco al inicio y al final
        texto = texto.trim();
        
        if (texto.isEmpty()) {
            return "";
        }
        
        // 4. Separar por palabras y convertir a formato Nombre Propio
        String[] palabras = texto.split(" ");
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < palabras.length; i++) {
            String palabra = palabras[i];
            if (!palabra.isEmpty()) {
                // Primera letra en mayúscula y el resto en minúscula
                String palabraFormateada = Character.toUpperCase(palabra.charAt(0)) + 
                                           palabra.substring(1).toLowerCase();
                resultado.append(palabraFormateada);
                
                // Añadir espacio entre palabras
                if (i < palabras.length - 1) {
                    resultado.append(" ");
                }
            }
        }
        
        return resultado.toString();
    }

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Aplicación de Consola: LimpiaTexto   ");
        System.out.println("=========================================");
        
        if (args.length > 0) {
            // Procesar los argumentos pasados por la línea de comandos
            String entrada = String.join(" ", args);
            System.out.println("Entrada: \"" + entrada + "\"");
            System.out.println("Salida:  \"" + limpiar(entrada) + "\"");
        } else {
            // Ejecución interactiva
            Scanner scanner = new Scanner(System.in);
            System.out.print("Ingrese el texto a limpiar: ");
            if (scanner.hasNextLine()) {
                String entrada = scanner.nextLine();
                System.out.println("Salida:  \"" + limpiar(entrada) + "\"");
            }
            scanner.close();
        }
    }
}
