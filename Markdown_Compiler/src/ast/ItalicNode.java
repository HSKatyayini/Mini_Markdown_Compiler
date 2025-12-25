package ast;

public class ItalicNode extends Node {

    private final String text;

    public ItalicNode(String text) {
        this.text = text;
    }

    @Override
    public String toHtml() {
        return "<em>" + text + "</em>";
    }
}
