package generator;

import ast.DocumentNode;

public class HtmlGenerator {

    public String generate(DocumentNode doc) {

        return """
        <!DOCTYPE html>
        <html>
        <head>
        <style>
            pre {
                background-color: #f5f5f5;
                border: 1px solid #cccccc;
                padding: 10px;
                border-radius: 4px;
                overflow-x: auto;
            }

            code {
                font-family: Consolas, monospace;
            }
            .language-java {
                color: #2c7be5;
                font-weight: bold;
            }

            .language-js {
                color: #d39e00;
                font-weight: bold;
            }
        </style>
        </head>
        <body>
        """
        + doc.toHtml() +
        """
        </body>
        </html>
        """;
    }
}
