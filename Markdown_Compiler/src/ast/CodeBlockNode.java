package ast;

public class CodeBlockNode extends Node {

    private final String language;
    private final String code;

    public CodeBlockNode(String language, String code) {
        this.language = language;
        this.code = code;
    }

    public String toHtml() {
        if (language == null || language.isEmpty()) {
            return "<pre><code>\n" + code + "\n</code></pre>\n";
        }
        return "<pre><code class=\"language-" + language + "\">\n"
                + code + "\n</code></pre>\n";
    }
}
