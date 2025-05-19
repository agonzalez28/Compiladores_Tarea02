package tarea2;

import java.io.*;
import java.util.*;
import java.util.regex.*;

public class AnalizadorLexico {
    // Mapa de expresiones regulares a tipos de token
    private static final LinkedHashMap<Pattern, TokenType> patrones = new LinkedHashMap<>();

    static {
        patrones.put(Pattern.compile("^\\{"), TokenType.L_LLAVE);
        patrones.put(Pattern.compile("^\\}"), TokenType.R_LLAVE);
        patrones.put(Pattern.compile("^\\["), TokenType.L_CORCHETE);
        patrones.put(Pattern.compile("^\\]"), TokenType.R_CORCHETE);
        patrones.put(Pattern.compile("^:"), TokenType.DOS_PUNTOS);
        patrones.put(Pattern.compile("^,"), TokenType.COMA);
        patrones.put(Pattern.compile("^\"(.*?)\""), TokenType.LITERAL_CADENA);
        patrones.put(Pattern.compile("^[0-9]+(\\.[0-9]+)?([eE][+-]?[0-9]+)?"), TokenType.LITERAL_NUM);
        patrones.put(Pattern.compile("^(true|TRUE)"), TokenType.PR_TRUE);
        patrones.put(Pattern.compile("^(false|FALSE)"), TokenType.PR_FALSE);
        patrones.put(Pattern.compile("^(null|NULL)"), TokenType.PR_NULL);
    }

    // Método principal que realiza el análisis léxico
    public static List<Token> analizar(String input) throws IOException {
        List<Token> tokens = new ArrayList<>();

        input = input.stripLeading();
        while (!input.isEmpty()) {
            boolean matched = false;

            for (Map.Entry<Pattern, TokenType> entry : patrones.entrySet()) {
                Matcher matcher = entry.getKey().matcher(input);
                if (matcher.find()) {
                    String lexema = matcher.group();
                    tokens.add(new Token(entry.getValue(), lexema));
                    input = input.substring(lexema.length()).stripLeading();
                    matched = true;
                    break;
                }
            }

            if (!matched) {
                throw new RuntimeException("Error léxico cerca de: " + input);
            }
        }

        // Se agrega EOF al final
        tokens.add(new Token(TokenType.EOF, "EOF"));
        return tokens;
    }

    // Método para leer el contenido del archivo
    public static String leerArchivo(String nombreArchivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea.trim()).append(" ");
            }
        }
        return sb.toString();
    }
}
