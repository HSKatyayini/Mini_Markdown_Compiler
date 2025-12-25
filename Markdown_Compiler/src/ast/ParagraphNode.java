package ast;

public class ParagraphNode extends Node {
    private final String text;

    public ParagraphNode(String text) {
        this.text = text;
    }

    public String toHtml() {
        return "<p>" + text + "</p>\n";
    }
}
