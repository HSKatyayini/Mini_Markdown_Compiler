package ast;

public class BoldNode extends Node {

    private final String text;

    public BoldNode(String text) {
        this.text = text;
    }

    @Override
    public String toHtml() {
        return "<strong>" + text + "</strong>";
    }
}
