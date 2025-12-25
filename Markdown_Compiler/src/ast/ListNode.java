package ast;

import java.util.ArrayList;
import java.util.List;

public class ListNode extends Node {
    private final List<ListItemNode> items = new ArrayList<>();

    public void addItem(ListItemNode item) {
        items.add(item);
    }

    public String toHtml() {
        StringBuilder html = new StringBuilder("<ul>\n");
        for (ListItemNode i : items) {
            html.append(i.toHtml());
        }
        html.append("</ul>\n");
        return html.toString();
    }
}
