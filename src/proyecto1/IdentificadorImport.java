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
public class IdentificadorImport {

    // Método que verifica si el archivo contiene declaraciones 'import' correctas
    public List<String> verificarImports(String nombreArchivo) {
        List<String> errores = new ArrayList<>();
        File archivo = new File(nombreArchivo);

        if (!archivo.exists() || !archivo.isFile()) {
            errores.add("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getDescription() + nombreArchivo);
            return errores;
        }

        try (Scanner lector = new Scanner(archivo)) {
            int numeroLinea = 1;
            boolean encontradoCodigo = false;

            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();

                // Verificar si hay código antes de una declaración 'import'
                if (!verificarCodigoAntesDeImport(linea, numeroLinea, errores)) {
                    encontradoCodigo = true;
                }

                // Verificar si se encuentra un 'import' después de código
                verificarImportDespuesDeCodigo(linea, numeroLinea, encontradoCodigo, nombreArchivo, errores);

                numeroLinea++;
            }

        } catch (FileNotFoundException e) {
            errores.add("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getDescription() + e.getMessage());
        }

        return errores;
    }

    // Método que verifica si hay código antes de una declaración 'import'
    private boolean verificarCodigoAntesDeImport(String linea, int numeroLinea, List<String> errores) {
        if (!linea.isEmpty() && !linea.startsWith("import") && !linea.startsWith("#")) {
            return false; 
        }
        return true; 
    }

    // Método que verifica si hay una declaración 'import' después de haber encontrado código
    private void verificarImportDespuesDeCodigo(String linea, int numeroLinea, boolean encontradoCodigo, String nombreArchivo, List<String> errores) {
        if (encontradoCodigo && linea.startsWith("import")) {
            errores.add("ERROR " + ErroresEnum.ERROR_IMPORT_NO_AL_INICIO.getCode() + " LINEA: " + numeroLinea + "- " + ErroresEnum.ERROR_IMPORT_NO_AL_INICIO.getDescription() );
        }
    }
}
