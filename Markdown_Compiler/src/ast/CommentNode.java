package ast;

public class CommentNode extends Node {
    private final String comment;

    public CommentNode(String comment) {
        this.comment = comment;
    }

    public String toHtml() {
        return "<!-- " + comment + " -->\n";
    }
}
