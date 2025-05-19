package tarea2;

/*Clase para representar un token tipo y su lexema */

public class Token {
    public final TokenType tipo;
    public final String lexema;

    public Token(TokenType tipo, String lexema) {
        this.tipo = tipo;
        this.lexema = lexema;
    }

    @Override
    public String toString() {
        return tipo + " : " + lexema;
    }
}

