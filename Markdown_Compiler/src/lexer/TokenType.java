package lexer;

/**
 * TokenType defines all tokens used by the Mini Markdown Compiler
 */
public enum TokenType {

  
    HASH,
    LIST_MARKER,
    TEXT,
    NEWLINE,
    TRIPLE_BACKTICK,
    CODE_LANG,
    COMMENT,
    DOUBLE_STAR,
    STAR,
    EOF
}
