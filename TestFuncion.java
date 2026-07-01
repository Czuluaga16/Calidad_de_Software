import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

/**
 * Clase TestFuncion
 * 
 * Clase encargada de automatizar las pruebas del método LimpiaTexto.limpiar.
 * Lee casos de prueba desde el archivo 'pruebas.txt'.
 * Cada prueba ocupa 2 líneas en el archivo:
 * - Línea de entrada
 * - Línea de resultado esperado
 */
public class TestFuncion {

    public static void main(String[] args) {
        String nombreArchivo = "pruebas.txt";
        
        System.out.println("=========================================");
        System.out.println("   Ejecutando Pruebas Automatizadas      ");
        System.out.println("=========================================");
        
        int totalPruebas = 0;
        int exitosas = 0;
        int fallidas = 0;
        int ultimaLineaProcesada = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo, java.nio.charset.StandardCharsets.UTF_8))) {
            String entrada;
            
            while ((entrada = reader.readLine()) != null) {
                totalPruebas++;
                ultimaLineaProcesada++;
                
                String esperado = reader.readLine();
                if (esperado == null) {
                    System.err.println("Advertencia: El archivo de pruebas finalizó de forma inesperada.");
                    System.err.println("Falta el resultado esperado para la prueba " + totalPruebas);
                    // Restamos la entrada que no tiene pareja de esperado para los totales correctos
                    totalPruebas--;
                    break;
                }
                ultimaLineaProcesada++;
                
                // Ejecutar la limpieza
                String obtenido = LimpiaTexto.limpiar(entrada);
                
                // Comparar resultado
                if (obtenido.equals(esperado)) {
                    exitosas++;
                    System.out.println("Prueba " + totalPruebas + ": Paso");
                } else {
                    fallidas++;
                    System.out.println("Prueba " + totalPruebas + ": Falló");
                    System.out.println("   [Detalle] Entrada:    \"" + entrada + "\"");
                    System.out.println("   [Detalle] Esperado:   \"" + esperado + "\"");
                    System.out.println("   [Detalle] Obtenido:   \"" + obtenido + "\"");
                }
            }
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: No se encontró el archivo de pruebas '" + nombreArchivo + "'.");
            System.err.println("Asegúrese de ejecutar el programa en el directorio donde se encuentra este archivo.");
            return;
        } catch (IOException e) {
            System.err.println("Error de lectura al procesar el archivo '" + nombreArchivo + "': " + e.getMessage());
            return;
        }
        
        // Calcular porcentaje de éxito
        double porcentajeExito = totalPruebas > 0 ? ((double) exitosas / totalPruebas) * 100 : 0;
        
        // Imprimir resumen final
        System.out.println("-----------------------");
        System.out.println("Pruebas ejecutadas: " + totalPruebas);
        System.out.println("Pruebas exitosas: " + exitosas);
        System.out.println("Pruebas fallidas: " + fallidas);
        System.out.println("Última línea procesada: " + ultimaLineaProcesada);
        System.out.printf("Porcentaje de éxito: %.0f%%\n", porcentajeExito);
        System.out.println("-----------------------");
    }
}
