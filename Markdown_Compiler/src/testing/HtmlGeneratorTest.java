package testing;
import static org.junit.Assert.*;

import org.junit.Test;

import ast.DocumentNode;
import generator.HtmlGenerator;
import lexer.Lexer;
import parser.Parser;

public class HtmlGeneratorTest {

    @Test
    public void testCodeBlockHtmlGeneration() {
        String input =
                "```java\n" +
                "System.out.println(\"Hello\");\n" +
                "```";

        DocumentNode doc =
                new Parser(new Lexer(input).tokenize()).parse();

        HtmlGenerator generator = new HtmlGenerator();
        String html = generator.generate(doc);

        assertTrue(html.contains("<pre>"));
        assertTrue(html.contains("language-java"));
    }

    @Test
    public void testHtmlWrapperGenerated() {
        String input = "Paragraph";
        DocumentNode doc =
                new Parser(new Lexer(input).tokenize()).parse();

        HtmlGenerator generator = new HtmlGenerator();
        String html = generator.generate(doc);

        assertTrue(html.contains("<html>"));
        assertTrue(html.contains("</html>"));
    }
}
