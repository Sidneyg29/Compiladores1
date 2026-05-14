/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public class ManejoErrores {

    public List<String> errores;
    private String nombreArchivoOriginal;

    public ManejoErrores(String nombreArchivo, List<String> errores) {
        this.nombreArchivoOriginal = nombreArchivo;
        this.errores = errores;
    }

    public void agregarError(int numeroLinea, String descripcion, int numeroError) {
        String error = "ERROR " + numeroError + ". LINEA " + numeroLinea + ". " + descripcion;
        errores.add(error);
    }

    public void generarArchivoErrores() {
               
        String nombreArchivoErrores = nombreArchivoOriginal.replace(".py", "-errores.txt");

        try (FileWriter writer = new FileWriter(nombreArchivoErrores)) {
            File archivo = new File(nombreArchivoOriginal);

            try (Scanner lector = new Scanner(archivo)) {
                int numeroLinea = 1;

                while (lector.hasNextLine()) {
                    String lineaOriginal = lector.nextLine();
                    writer.write(String.format("%03d %s%n", numeroLinea, lineaOriginal));
                    numeroLinea++;
                }
               
                // Agregar los errores al final del archivo si se encuentran en cualquier línea
                if (!errores.isEmpty()) {
                    writer.write("\n\nErrores detectados:\n");
                    for (String error : errores) {
                        
                        writer.write(error + "\n");
                    }
                }
            } catch (IOException e) {
                System.out.println("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_SE_CREO.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_SE_CREO.getDescription() + e.getMessage());
            }
        } catch (IOException e) {
            System.out.println("ERROR " + ErroresEnum.ERROR_NO_SE_CREO_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_NO_SE_CREO_ARCHIVO.getDescription() + e.getMessage());
        }
    }

    
    // Método que verifica y agrega errores basados en las clases de análisis anteriores
    public void verificarErrores(String nombreArchivo) {

        IdentificadorVariables identificadorVariables = new IdentificadorVariables();
        IdentificadorImport identificadorImport = new IdentificadorImport();
        IdentificadorTokens identificadorTokens = new IdentificadorTokens();
        IdentificadorInput identificadorInput = new IdentificadorInput();

        // Verificar variables
        List<String> erroresVariables = identificadorVariables.verificarVariables(nombreArchivo);
        for (String error : erroresVariables) {
            agregarError(extraerNumeroLinea(error), extraerDescripcion(error), 100);
        }

        // Verificar imports
        List<String> erroresImports = identificadorImport.verificarImports(nombreArchivo);
        for (String error : erroresImports) {
            agregarError(extraerNumeroLinea(error), extraerDescripcion(error), 200);
        }

        // Verificar tokens de comparación
        List<String> erroresTokens = identificadorTokens.verificarTokens(nombreArchivo);
        for (String error : erroresTokens) {
            agregarError(extraerNumeroLinea(error), extraerDescripcion(error), 300);
        }

        // Verificar sintaxis de input
        List<String> erroresInput = identificadorInput.verificarInput(nombreArchivo);
        for (String error : erroresInput) {
            agregarError(extraerNumeroLinea(error), extraerDescripcion(error), 400);
        }
    }

    // Métodos auxiliares para extraer información de las descripciones de error
    private int extraerNumeroLinea(String error) {
        // Extraer el número de línea de un string de error
        String[] partes = error.split(" ");
        return Integer.parseInt(partes[1].replace("LINEA:", ""));
    }

    private String extraerDescripcion(String error) {
        // Extraer la descripción del error
        return error.substring(error.indexOf(". ") + 2);
    }

}
