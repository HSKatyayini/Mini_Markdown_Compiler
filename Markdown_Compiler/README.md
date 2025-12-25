# Mini Markdown Compiler

## 📌 Project Overview
The Mini Markdown Compiler is a Java-based project that converts a simplified version of Markdown syntax into HTML output.  
This project is designed using **compiler design principles** to demonstrate how real compilers work in a simplified and practical manner.

The compiler takes Markdown input from the user, processes it through multiple phases, and generates structured HTML output that can be rendered in a browser.

---

## 🎯 Objectives
- To understand and apply compiler design concepts
- To implement lexical analysis, parsing, AST construction, and code generation
- To convert Markdown syntax into valid HTML
- To ensure correctness using unit testing and edge case handling

---

## 🧠 Compiler Phases Implemented

### 1. Lexical Analysis (Lexer)
- Reads the input character by character
- Converts raw input into meaningful tokens
- Identifies tokens such as:
  - Heading (`#`)
  - List item (`-`)
  - Bold (`**`)
  - Italic (`*`)
  - Code block (```)
  - Comment (`//`)
  - Plain text

### 2. Syntax Analysis (Parser)
- Reads the sequence of tokens produced by the lexer
- Validates the syntax according to defined grammar rules
- Builds the Abstract Syntax Tree (AST)
- Handles syntax errors such as unclosed code blocks

### 3. Abstract Syntax Tree (AST)
- Represents the logical structure of the Markdown document
- Uses node-based classes such as:
  - DocumentNode
  - ParagraphNode
  - HeadingNode
  - ListNode
  - ListItemNode
  - BoldNode
  - ItalicNode
  - CodeBlockNode
- Each node is responsible for converting itself into HTML

### 4. Code Generation (HTML Generator)
- Traverses the AST
- Converts each node into its corresponding HTML representation
- Adds minimal CSS for styling code blocks
- Generates a complete HTML document

---

## ✨ Supported Markdown Features
- Headings (`#`)
- Paragraphs
- Unordered lists (`-`)
- Bold text (`**text**`) – standalone lines
- Italic text (`*text*`) – standalone lines
- Code blocks with optional language
- Comment lines (ignored during output generation)

---

## 🧪 Unit Testing
Unit testing is implemented using **JUnit 4**.

Separate test classes are created for different compiler components:
- `LexerTest` – Tests tokenization logic
- `ParserTest` – Tests AST construction and error handling
- `GeneratorTest` – Tests HTML generation and output structure

### Edge Cases Covered
- Unclosed code blocks
- Empty input
- Plain text without markdown
- Single list item
- Comments mixed with markdown
- Mixed markdown elements in a single document

---

## ▶️ How to Run the Project

1. Open the project in **Eclipse**
2. Run the `Main.java` file
3. Enter Markdown input line by line
4. Type `END` to finish input
5. The generated HTML output will be displayed in the console

---

## ▶️ How to Run Unit Tests

1. Ensure **JUnit 4** is added to the project build path
2. Navigate to the `test` package
3. Right-click on any test class
4. Select **Run As → JUnit Test**
5. Green bar indicates all tests passed successfully

---

## 🛠 Technologies Used
- Java
- Eclipse IDE
- JUnit 4
- Basic HTML & CSS

---

## 📚 Learning Outcomes
- Practical understanding of compiler phases
- Hands-on experience with lexical analysis and parsing
- Knowledge of AST-based design
- Experience in writing unit tests and handling edge cases
- Improved understanding of clean code and modular design

---

## ✅ Conclusion
This Mini Markdown Compiler project successfully demonstrates how compiler design concepts can be applied to solve real-world problems.  
The modular design, robust error handling, and comprehensive unit testing make the project easy to understand, extend, and maintain.
