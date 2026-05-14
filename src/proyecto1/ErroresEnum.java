/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

/**
 *
 * @author SidneyGuerrero-305420066
 */
public enum ErroresEnum {

    // Errores de import
    ERROR_IMPORT_NO_AL_INICIO(200, "EL 'IMPORT' NO ESTA DECLARADO AL INICIO DEL CODIGO. "),
    IMPORT_CORRECTO(777, "HAY DECLARACIONES 'IMPORT' INDICADAS CORECTAMENTE AL INICIO DEL CODIGO. "),
    
    // Errores del archivo
    ERROR_ARCHIVO_NO_CONTIENE_LA_EXTENSION(201, "EL ARCHIVO NO TIENE LA EXTENSION .py "),
    ERROR_ARCHIVO_NO_EXISTE(202, "EL ARCHIVO NO EXISTE O NO ES VALIDO. "),
    ERROR_AL_LEER_EL_ARCHIVO(203, "AL LEER EL ARCHIVO: "),
    ERROR_RESPETAR_EL_FORMATO(204, "CONTENIDO DEL ARCHIVO RESPETANDO EL FORMATO ORIGINAL. "),
    ERROR_ARCHIVO_NO_SE_ENCUENTRA(206, "NO SE PUDO ENCONTRAR EL ARCHIVO. "),
    ERROR_NO_HAY_NOMBRE(207, "NO SE INDICO EL NOMBRE DEL ARCHIVO PARA ANALIZAR. "),
    ERROR_ARCHIVO_NO_SE_CREO(285, "Al LEER EL ARCHIVO DE ERRORES. "),
    ERROR_NO_SE_CREO_ARCHIVO(286, "NO SE PUEDE CREAR EL ARCHIVO DE ERRORES: "),
    
    // Errores de identificadores
    ERROR_IDENTIFICADOR_INVALIDO_INICIO(300, "El IDENTIFICADOR DEBE COMENZAR CON UNA LETRA O UN GUION BAJO. "),
    ERROR_PALABRA_RESERVADA(301, "El IDENTIFICADOR es una palabra RESERVADA. "),
    ERROR_IDENTIFICADOR_CARACTERES_INVALIDOS(302, "El IDENTIFICADOR SOLO PUEDE CONTENER LETRAS, DIGITOS O GUIONES BAJOS. "),
    ERROR_MULTIPLES_VARIABLES(303, "LA LINEA NO DEBE CONTENER MULTIPLES VARIABLES. "),
    ERROR_NO_ESTA_CORRECTO(304, "EL IDENTIFICADOR NO ESTA CORRECTAMENTE DEFINIDO. "),

    // Errores de sintaxis de input
    ERROR_SINTAXIS_INPUT_INVALIDA(400, "LA SINTAXIS DE LA FUNCION IMPUT ES INVALIDA. "),
    
    // Errores de tokens de comparación
    ERROR_TOKEN_COMPARACION_INVALIDO(500, "SE ENCONTRO UN TOKEN DE COMPARACION INVALIDO. "),
    
    // Otros mensajes
    ERROR_DESCONOCIDO(999, "DESCONOCIDO. "),
    total_comentarios(555, "TOTAL DE COMENTARIOS DE UNA LINEA EN EL ARCHIVO: "),
    NO_HAY_ERRORES(888, "NO SE ENCONTRARON ERRORES EN LAS VARIABLES.");
    
    
    public final int code;
    public final String description;

    ErroresEnum(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

}
