/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public class IdentificadorTokens {

    // Mapa para almacenar los operadores de comparación y su conteo
    private Map<String, Integer> operadoresComparacion = new HashMap<>();
    private static final String[] OPERADORES = {"==", "!=", "<", ">", "<=", ">="};

    public IdentificadorTokens() {
        for (String operador : OPERADORES) {
            operadoresComparacion.put(operador, 0);
        }
    }

    List<String> errores = new ArrayList<>();

    // Método que cuenta los operadores de comparación en el archivo
    public void contarTokensComparacion(String nombreArchivo) {
        File archivo = new File(nombreArchivo);

        if (!archivo.exists() || !archivo.isFile()) {
            errores.add("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getDescription());
            return;
        }

        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();

                // Contar la cantidad de cada operador de comparación en la línea
                for (String operador : operadoresComparacion.keySet()) {
                    int contadorEnLinea = contarOcurrencias(linea, operador);
                    operadoresComparacion.put(operador, operadoresComparacion.get(operador) + contadorEnLinea);
                }
            }
        } catch (FileNotFoundException e) {
            errores.add("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getDescription() + e.getMessage());
        }
    }

    // Método auxiliar para contar las ocurrencias de un operador en una línea
    private int contarOcurrencias(String linea, String operador) {
        int contador = 0;
        int indice = linea.indexOf(operador);
        while (indice != -1) {
            contador++;
            indice = linea.indexOf(operador, indice + operador.length());
        }
        return contador;
    }

    // Método que imprime el resultado del conteo de tokens de operadores de comparación
    public List<String> imprimirResultado() {
        List<String> errores = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : operadoresComparacion.entrySet()) {
            String operador = entry.getKey();
            int cantidad = entry.getValue();
            if (cantidad > 0) {
                errores.add("Total de tokens: " + operador + "  Cantidad: " + cantidad);
            }
        }
        return errores;
    }

    // Método que verifica los tokens de comparación en cada línea del archivo
    public List<String> verificarTokens(String nombreArchivo) {

        File archivo = new File(nombreArchivo);

        try (Scanner lector = new Scanner(archivo)) {
            int numeroLinea = 1;

            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();

                // Verificar si la línea contiene algún operador de comparación
                for (String operador : OPERADORES) {
                    if (linea.contains(operador)) {
                        errores.add("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_TOKEN_COMPARACION_INVALIDO.getDescription());
                    }
                }
                numeroLinea++;
            }

        } catch (FileNotFoundException e) {
            errores.add("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_SE_ENCUENTRA);
        }
        return errores;
    }
}
