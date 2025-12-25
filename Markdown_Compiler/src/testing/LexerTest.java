package testing;
import static org.junit.Assert.*;

import java.util.List;

import org.junit.Test;

import lexer.Lexer;
import lexer.Token;
import lexer.TokenType;

public class LexerTest {

    @Test
    public void testHeadingToken() {
        List<Token> tokens = new Lexer("# Hello").tokenize();
        assertEquals(TokenType.HASH, tokens.get(0).getType());
        assertEquals(TokenType.TEXT, tokens.get(1).getType());
    }

    @Test
    public void testListToken() {
        List<Token> tokens = new Lexer("- Item").tokenize();
        assertEquals(TokenType.LIST_MARKER, tokens.get(0).getType());
        assertEquals(TokenType.TEXT, tokens.get(1).getType());
    }

    @Test
    public void testParagraphToken() {
        List<Token> tokens = new Lexer("Paragraph").tokenize();
        assertEquals(TokenType.TEXT, tokens.get(0).getType());
    }

    @Test
    public void testBoldToken() {
        List<Token> tokens = new Lexer("**Bold**").tokenize();
        assertEquals(TokenType.DOUBLE_STAR, tokens.get(0).getType());
        assertEquals(TokenType.TEXT, tokens.get(1).getType());
        assertEquals(TokenType.DOUBLE_STAR, tokens.get(2).getType());
    }

    @Test
    public void testItalicToken() {
        List<Token> tokens = new Lexer("*Italic*").tokenize();
        assertEquals(TokenType.STAR, tokens.get(0).getType());
        assertEquals(TokenType.TEXT, tokens.get(1).getType());
        assertEquals(TokenType.STAR, tokens.get(2).getType());
    }

    @Test
    public void testCommentToken() {
        List<Token> tokens = new Lexer("// comment").tokenize();
        assertEquals(TokenType.COMMENT, tokens.get(0).getType());
    }
}
