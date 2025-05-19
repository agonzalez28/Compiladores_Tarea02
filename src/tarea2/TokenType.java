package tarea2;

public enum TokenType {
    L_LLAVE,         // {
    R_LLAVE,         // }
    L_CORCHETE,      // [
    R_CORCHETE,      // ]
    DOS_PUNTOS,      // :
    COMA,            // ,
    LITERAL_CADENA,  // cadena
    LITERAL_NUM,     // numero
    PR_TRUE,         // true
    PR_FALSE,        // false
    PR_NULL,         // null
    EOF              // final del archivo
}
