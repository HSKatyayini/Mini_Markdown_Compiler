package testing;
import static org.junit.Assert.*;

import org.junit.Test;

import ast.DocumentNode;
import error.CompilerException;
import lexer.Lexer;
import parser.Parser;

public class ParserTest {

  
    @Test
    public void testDocumentNodeCreation() {
        String input = "# Title\nParagraph";
        DocumentNode doc = new Parser(new Lexer(input).tokenize()).parse();
        assertNotNull(doc);
    }

  
    @Test
    public void testParagraphParsing() {
        String input = "This is a paragraph";
        DocumentNode doc = new Parser(new Lexer(input).tokenize()).parse();
        assertTrue(doc.toHtml().contains("<p>This is a paragraph</p>"));
    }

  
    @Test
    public void testHeadingParsing() {
        String input = "# Heading";
        DocumentNode doc = new Parser(new Lexer(input).tokenize()).parse();
        assertTrue(doc.toHtml().contains("<h1>Heading</h1>"));
    }

   
    @Test
    public void testListParsing() {
        String input = "- Item one";
        DocumentNode doc = new Parser(new Lexer(input).tokenize()).parse();

        String html = doc.toHtml();
        assertTrue(html.contains("<ul>"));
        assertTrue(html.contains("<li>Item one</li>"));
    }

   
    @Test
    public void testBoldParsing() {
        String input = "**Bold Text**";
        DocumentNode doc = new Parser(new Lexer(input).tokenize()).parse();
        assertTrue(doc.toHtml().contains("<strong>Bold Text</strong>"));
    }

   
    @Test
    public void testItalicParsing() {
        String input = "*Italic Text*";
        DocumentNode doc = new Parser(new Lexer(input).tokenize()).parse();
        assertTrue(doc.toHtml().contains("<em>Italic Text</em>"));
    }

   
    @Test(expected = CompilerException.class)
    public void testUnclosedCodeBlock() {
        String input = "```java\nSystem.out.println(\"Hi\");";
        new Parser(new Lexer(input).tokenize()).parse();
    }
}
