/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public class IdentificadorVariables {

    // Palabras reservadas en Python
    private static final Set<String> PALABRAS_RESERVADAS = new HashSet<>(Arrays.asList(
            "import", "break", "elif", "or", "def", "continue", "False", "pass", "for", "else",
            "finally", "raise", "if", "and", "from", "True", "print", "as", "global", "with",
            "return", "assert", "is", "yield", "in", "async", "lambda", "not", "while", "await",
            "None", "del", "try", "class", "nonlocal", "except", "range", "input"
    ));

    private List<String> errores = new ArrayList<>(); 
    int numeroLinea = 1;

    // Método que valida si un identificador de variable es correcto
    public boolean esIdentificadorValido(String identificador) {
        // Verificar si está vacío
        if (identificador == null || identificador.isEmpty()) {
            return false;
        }

        // Verificar si es una palabra reservada
        if (PALABRAS_RESERVADAS.contains(identificador)) {
             errores.add("ERROR " + ErroresEnum.ERROR_PALABRA_RESERVADA.getCode() + "LINEA: " + numeroLinea + "- " + ErroresEnum.ERROR_PALABRA_RESERVADA.getDescription());
            return false;
        }

        // Verificar que el primer carácter sea una letra o un guion bajo
        char primerCaracter = identificador.charAt(0);
        if (!Character.isLetter(primerCaracter) && primerCaracter != '_') {
            errores.add("ERROR " + ErroresEnum.ERROR_IDENTIFICADOR_INVALIDO_INICIO.getCode() + " LINEA: " + numeroLinea + "- " + ErroresEnum.ERROR_IDENTIFICADOR_INVALIDO_INICIO.getDescription());
            return false;
        }

        // Verificar que los caracteres posteriores sean letras, dígitos o guion bajo
        for (int i = 1; i < identificador.length(); i++) {
            char caracter = identificador.charAt(i);
            if (!Character.isLetterOrDigit(caracter) && caracter != '_') {
                errores.add("ERROR " + ErroresEnum.ERROR_IDENTIFICADOR_CARACTERES_INVALIDOS.getCode() + " LINEA: " + numeroLinea + "- " + ErroresEnum.ERROR_IDENTIFICADOR_CARACTERES_INVALIDOS.getDescription());

                return false;
            }
        }
        return true;
    }

    // Método que lee un archivo y verifica las variables línea por línea
    public List<String> verificarVariables(String nombreArchivo) {
        List<String> errores = new ArrayList<>();
        File archivo = new File(nombreArchivo);

        try (Scanner lector = new Scanner(archivo)) {

            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();

                // Ignorar líneas que contienen llamadas a funciones como print()
                if (linea.contains("print(")) {
                    numeroLinea++;
                    continue; // Ignorar esta línea
                }
                // Asegurarse de que la línea no contenga "==" antes de buscar "="
                if (linea.contains("=") && !linea.contains("==") && !linea.contains("!=") && !linea.contains("<=")) {
                    String[] partes = linea.split("=");

                    // El lado izquierdo de la asignación es el posible identificador de la variable
                    String posibleIdentificador = partes[0].trim();

                    // Validar el identificador
                    if (!esIdentificadorValido(posibleIdentificador)) {
                        errores.add("ERROR " + ErroresEnum.ERROR_NO_ESTA_CORRECTO.getCode() + " LINEA: " + numeroLinea + "- " + ErroresEnum.ERROR_NO_ESTA_CORRECTO.getDescription());
                    }
                }

                numeroLinea++;
            }

        } catch (FileNotFoundException e) {
            errores.add("ERROR " + ErroresEnum.ERROR_NO_ESTA_CORRECTO.getCode() + "- " + ErroresEnum.ERROR_ARCHIVO_NO_SE_ENCUENTRA.getDescription() + nombreArchivo);
        }

        return errores;
    }
}
