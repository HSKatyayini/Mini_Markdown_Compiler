package parser;

import java.util.List;

import ast.*;
import error.CompilerException;
import lexer.Token;
import lexer.TokenType;

public class Parser {

    private final List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public DocumentNode parse() {
        DocumentNode doc = new DocumentNode();

        while (!check(TokenType.EOF)) {

            if (match(TokenType.COMMENT)) {
                // ignore comment
            }

            else if (match(TokenType.HASH)) {
                doc.add(new HeadingNode(consume(TokenType.TEXT).getValue()));
            }

            else if (match(TokenType.DOUBLE_STAR)) {
                String t = consume(TokenType.TEXT).getValue();
                consume(TokenType.DOUBLE_STAR);
                doc.add(new BoldNode(t));
            }

            else if (match(TokenType.STAR)) {
                String t = consume(TokenType.TEXT).getValue();
                consume(TokenType.STAR);
                doc.add(new ItalicNode(t));
            }

            else if (match(TokenType.LIST_MARKER)) {
                ListNode list = new ListNode();
                list.addItem(new ListItemNode(consume(TokenType.TEXT).getValue()));
                doc.add(list);
            }

            else if (match(TokenType.TRIPLE_BACKTICK)) {
                String lang = match(TokenType.CODE_LANG) ? previous().getValue() : "";
                consume(TokenType.NEWLINE);

                StringBuilder code = new StringBuilder();
                while (!check(TokenType.TRIPLE_BACKTICK)) {
                    if (check(TokenType.EOF)) {
                        throw new CompilerException("Unclosed code block");
                    }
                    code.append(advance().getValue()).append("\n");
                }
                consume(TokenType.TRIPLE_BACKTICK);
                doc.add(new CodeBlockNode(lang, code.toString()));
            }

            else if (match(TokenType.TEXT)) {
                doc.add(new ParagraphNode(previous().getValue()));
            }

            else {
                advance();
            }
        }
        return doc;
    }

    private boolean match(TokenType t) {
        if (check(t)) {
            advance();
            return true;
        }
        return false;
    }

    private Token consume(TokenType t) {
        if (check(t)) return advance();
        throw new CompilerException("Expected " + t);
    }

    private boolean check(TokenType t) {
        return tokens.get(pos).getType() == t;
    }

    private Token advance() {
        return tokens.get(pos++);
    }

    private Token previous() {
        return tokens.get(pos - 1);
    }
}
