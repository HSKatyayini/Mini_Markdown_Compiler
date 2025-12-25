package lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private final String input;
    private int position = 0;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (position < input.length()) {

            // Comment //
            if (input.startsWith("//", position)) {
                position += 2;
                StringBuilder c = new StringBuilder();
                while (position < input.length() && input.charAt(position) != '\n') {
                    c.append(input.charAt(position++));
                }
                tokens.add(new Token(TokenType.COMMENT, c.toString().trim()));
            }

            // Code block ```
            else if (input.startsWith("```", position)) {
                position += 3;
                tokens.add(new Token(TokenType.TRIPLE_BACKTICK, "```"));

                StringBuilder lang = new StringBuilder();
                while (position < input.length() && input.charAt(position) != '\n') {
                    lang.append(input.charAt(position++));
                }
                if (lang.length() > 0) {
                    tokens.add(new Token(TokenType.CODE_LANG, lang.toString().trim()));
                }
            }

            // Bold **
            else if (input.startsWith("**", position)) {
                tokens.add(new Token(TokenType.DOUBLE_STAR, "**"));
                position += 2;
            }

            // Italic *
            else if (input.charAt(position) == '*') {
                tokens.add(new Token(TokenType.STAR, "*"));
                position++;
            }

            // Heading #
            else if (input.charAt(position) == '#') {
                tokens.add(new Token(TokenType.HASH, "#"));
                position++;
            }

            // List -
            else if (input.charAt(position) == '-') {
                tokens.add(new Token(TokenType.LIST_MARKER, "-"));
                position++;
            }

            // New line
            else if (input.charAt(position) == '\n') {
                tokens.add(new Token(TokenType.NEWLINE, "\n"));
                position++;
            }

            // Skip spaces
            else if (input.charAt(position) == ' ') {
                position++;
            }

            // TEXT (FIXED: stop on *)
            else {
                StringBuilder text = new StringBuilder();
                while (position < input.length()
                        && input.charAt(position) != '\n'
                        && !input.startsWith("```", position)
                        && !input.startsWith("//", position)
                        && input.charAt(position) != '#'
                        && input.charAt(position) != '-'
                        && input.charAt(position) != '*') {
                    text.append(input.charAt(position++));
                }
                tokens.add(new Token(TokenType.TEXT, text.toString().trim()));
            }
        }

        tokens.add(new Token(TokenType.EOF, null));
        return tokens;
    }
}
