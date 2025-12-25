package ast;

import java.util.ArrayList;
import java.util.List;

public class DocumentNode extends Node {
    private final List<Node> children = new ArrayList<>();

    public void add(Node node) {
        children.add(node);
    }

    @Override
    public String toHtml() {
        StringBuilder html = new StringBuilder();
        for (Node n : children) {
            html.append(n.toHtml()).append("\n");
        }
        return html.toString();
    }
}
