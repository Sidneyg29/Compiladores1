/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto1;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public class Proyecto1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        // Codigo visto en la Tutoria
        String nombreArchivo;
        if (args.length > 0) {
            nombreArchivo = args[0];
            //Validar que sea extensión .py
            if (nombreArchivo.endsWith(".py")) {
                File archivo = new File(nombreArchivo);
                List<String> errores = new ArrayList<>();

                if (archivo.exists() && archivo.isFile()) {

                    Analisis analizarArchivo = new Analisis();
                    analizarArchivo.analizarArchivo(nombreArchivo);

                    Comentarios contadorComentarios = new Comentarios();
                    int totalComentarios = contadorComentarios.contarComentarios(nombreArchivo);
                    if (totalComentarios >= 0) {
                        errores.add(ErroresEnum.total_comentarios.getDescription() + totalComentarios);
                    }

                    IdentificadorImport identificadorImport = new IdentificadorImport();
                    List<String> erroresImport = identificadorImport.verificarImports(nombreArchivo);
                    if (!erroresImport.isEmpty()) {
                        for (String error : erroresImport) {
                            System.out.println(error);
                            errores.add(error);
                        }
                    } else {
                        errores.add(ErroresEnum.IMPORT_CORRECTO.getDescription());
                    }

                    IdentificadorTokens contadorTokens = new IdentificadorTokens();
                    contadorTokens.contarTokensComparacion(nombreArchivo);
                    

                    for (String error : contadorTokens.imprimirResultado()) {
                        errores.add(error);
                    }

                    IdentificadorVariables identificadorVariables = new IdentificadorVariables();
                    List<String> erroresVariables = identificadorVariables.verificarVariables(nombreArchivo);
                    if (!erroresVariables.isEmpty()) {
                        for (String error : erroresVariables) {
                            System.out.println(error);
                            errores.add(error);
                        }
                    } else {
                        System.out.println(ErroresEnum.NO_HAY_ERRORES.getDescription());
                    }

                    IdentificadorInput identificadorInput = new IdentificadorInput();
                    List<String> erroresInput = identificadorInput.verificarInput(nombreArchivo);

                    for (String error : erroresInput) {
                        System.out.println(error);
                        errores.add(error);
                    }

                    ManejoErrores manejoErrores = new ManejoErrores(nombreArchivo, errores);
                    manejoErrores.generarArchivoErrores();

                } else {
                    errores.add("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_EXISTE.getDescription());
                }
            } else {
                System.out.println("ERROR " + ErroresEnum.ERROR_ARCHIVO_NO_CONTIENE_LA_EXTENSION.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_CONTIENE_LA_EXTENSION.getDescription());
            }
        } else {
            System.out.println("ERROR " + ErroresEnum.ERROR_NO_HAY_NOMBRE.getCode() + "- " + ErroresEnum.ERROR_NO_HAY_NOMBRE.getDescription());
        }
    }
}
