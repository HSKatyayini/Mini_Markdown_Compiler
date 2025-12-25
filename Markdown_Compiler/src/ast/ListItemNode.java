package ast;

public class ListItemNode extends Node {
    private final String text;

    public ListItemNode(String text) {
        this.text = text;
    }

    public String toHtml() {
        return "<li>" + text + "</li>\n";
    }
}
