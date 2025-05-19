package tarea2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Lee el archivo fuente
            String entrada = AnalizadorLexico.leerArchivo("fuente.txt");

            // Ejecuta el analizador lexico
            List<Token> tokens = AnalizadorLexico.analizar(entrada);

            System.out.println("Tokens:");
            for (Token token : tokens) {
                System.out.println(token);
            }

            // Ejecuta el parser
            Parser parser = new Parser(tokens);
            parser.parse();

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
