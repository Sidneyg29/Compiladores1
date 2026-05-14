/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public class IdentificadorInput {

    public List<String> validarInput(String linea) {
        List<String> errores = new ArrayList<>();

        // Patrón para verificar la sintaxis es: variable=input("prompt")
        String patron = "^\\s*[a-zA-Z_][a-zA-Z0-9_]*\\s*=\\s*input\\s*\\(\\s*\".*?\"\\s*\\)\\s*$";

        // Comprobar si la línea contiene 'input' y no tiene múltiples variables
        if (linea.contains("input")) {
            // Verificar que no contenga comas antes del '='
            if (linea.contains(",")) {
               errores.add("ERROR " + ErroresEnum.ERROR_SINTAXIS_INPUT_INVALIDA.getCode() + "- " + ErroresEnum.ERROR_SINTAXIS_INPUT_INVALIDA.getDescription() + " " + linea);
            } else if (!linea.matches(patron)) {
                errores.add("ERROR " + ErroresEnum.ERROR_SINTAXIS_INPUT_INVALIDA.getCode() + "- " + ErroresEnum.ERROR_SINTAXIS_INPUT_INVALIDA.getDescription() + " " + linea);
            }
        }

        return errores;
    }

    // Método para verificar la sintaxis de input en cada línea del archivo
    public List<String> verificarInput(String nombreArchivo) {
        List<String> errores = new ArrayList<>();
        File archivo = new File(nombreArchivo);

        try (Scanner lector = new Scanner(archivo)) {

            int numeroLinea = 1;

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                List<String> erroresLinea = validarInput(linea);

                for (String error : erroresLinea) {
                    errores.add(error + " LINEA: " + numeroLinea );
                }

                numeroLinea++;
            }

        } catch (FileNotFoundException e) {
            errores.add("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_SE_ENCUENTRA.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_SE_ENCUENTRA.getDescription() + nombreArchivo);
        }

        return errores;
    }
}
