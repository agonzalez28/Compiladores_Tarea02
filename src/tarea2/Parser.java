package tarea2;

import java.util.List;

public class Parser {
    private final List<Token> tokens;
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // Método donde comienza el análisis sintáctico
    public void parse() {
        try {
            json();
            System.out.println("El archivo es sintacticamente correcto");
        } catch (RuntimeException e) {
            System.err.println("Error sintactico en: " + e.getMessage());
        }
    }

    //json 
    private void json() {
        element();
        match(TokenType.EOF);
    }

    private void element() {
        if (check(TokenType.L_LLAVE)) {
            object();
        } else if (check(TokenType.L_CORCHETE)) {
            array();
        } else {
            error("Se esperaba un objeto o array");
        }
    }

    private void object() {
        match(TokenType.L_LLAVE);
        if (check(TokenType.R_LLAVE)) {
            match(TokenType.R_LLAVE);
        } else {
            attributesList();
            match(TokenType.R_LLAVE);
        }
    }

    private void attributesList() {
        attribute();
        while (check(TokenType.COMA)) {
            match(TokenType.COMA);
            attribute();
        }
    }

    private void attribute() {
        match(TokenType.LITERAL_CADENA);
        match(TokenType.DOS_PUNTOS);
        attributeValue();
    }

    private void attributeValue() {
        if (check(TokenType.LITERAL_CADENA)) {
            match(TokenType.LITERAL_CADENA);
        } else if (check(TokenType.LITERAL_NUM)) {
            match(TokenType.LITERAL_NUM);
        } else if (check(TokenType.PR_TRUE)) {
            match(TokenType.PR_TRUE);
        } else if (check(TokenType.PR_FALSE)) {
            match(TokenType.PR_FALSE);
        } else if (check(TokenType.PR_NULL)) {
            match(TokenType.PR_NULL);
        } else if (check(TokenType.L_LLAVE) || check(TokenType.L_CORCHETE)) {
            element();
        } else {
            error("Valor no válido en el atributo");
        }
    }

    private void array() {
        match(TokenType.L_CORCHETE);
        if (check(TokenType.R_CORCHETE)) {
            match(TokenType.R_CORCHETE);
        } else {
            elementList();
            match(TokenType.R_CORCHETE);
        }
    }

    private void elementList() {
        element();
        while (check(TokenType.COMA)) {
            match(TokenType.COMA);
            element();
        }
    }

    // Metodos auxiliares para verificaciones y controles

    private void match(TokenType esperado) {
        if (check(esperado)) {
            // Solo avanzar si no estamos en el último token EOF
            if (!isAtEnd() || esperado == TokenType.EOF) {
                advance();
            }
        } else {
            error("Se esperaba " + esperado + " pero se encontró " + peek().tipo);
        }
    }

    private boolean check(TokenType tipo) {
        if (isAtEnd()) return tipo == TokenType.EOF;
        return peek().tipo == tipo;
    }

    private Token advance() {
        if (!isAtEnd()) current++;
        return previous();
    }

    private boolean isAtEnd() {
        return peek().tipo == TokenType.EOF;
    }

    private Token peek() {
        return tokens.get(current);
    }

    private Token previous() {
        return tokens.get(current - 1);
    }

    private void error(String mensaje) {
        throw new RuntimeException(mensaje + " en el token: " + peek().lexema);
    }
}
