package ast;

public class HeadingNode extends Node {
    private final String text;

    public HeadingNode(String text) {
        this.text = text;
    }

    public String toHtml() {
        return "<h1>" + text + "</h1>\n";
    }
}
