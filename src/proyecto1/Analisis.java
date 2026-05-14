/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public class Analisis {

    public void analizarArchivo(String nombreArchivo) {
        if (!validarExtension(nombreArchivo)) {
            return;
        }

        if (!verificarExistenciaArchivo(nombreArchivo)) {
            return;
        }

        leerArchivo(nombreArchivo);
    }

    private boolean validarExtension(String nombreArchivo) {
        if (!nombreArchivo.endsWith(".py")) {
            System.out.println("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_CONTIENE_LA_EXTENSION.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_CONTIENE_LA_EXTENSION.getDescription());
            return false;
        }
        return true;
    }

    private boolean verificarExistenciaArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists() || !archivo.isFile()) {
            System.out.println("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getDescription());
            return false;
        }
        return true;
    }

    private void leerArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                // Imprimir la línea respetando espacios y mayúsculas/minúsculas
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getDescription() + e.getMessage());
        }
    }
}
