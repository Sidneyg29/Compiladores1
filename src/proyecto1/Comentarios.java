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
public class Comentarios {

    // Clase para contar los comentarios de una línea en el archivo
    public int contarComentarios(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        int contadorComentarios = 0;

        // Verificar si el archivo existe
        if (!archivo.exists() || !archivo.isFile()) {
            System.out.println("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getDescription());
            return -1;
        }

        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();

                // Verificar si la línea contiene un comentario de una sola línea
                if (linea.contains("#")) {
                    // Incrementar el contador de comentarios
                    contadorComentarios++;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("ERROR " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getCode() + "- " + ErroresEnum.ERROR_AL_LEER_EL_ARCHIVO.getDescription() + e.getMessage());
            return -1;
        }

        return contadorComentarios;
    }
}
