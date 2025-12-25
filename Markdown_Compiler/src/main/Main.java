package main;

import java.util.Scanner;

import ast.DocumentNode;
import generator.HtmlGenerator;
import lexer.Lexer;
import parser.Parser;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StringBuilder input = new StringBuilder();

        System.out.println("Enter Markdown (END to finish):");

        while (true) {
            String line = sc.nextLine();
            if (line.equals("END")) break;
            input.append(line).append("\n");
        }

        Lexer lexer = new Lexer(input.toString());
        Parser parser = new Parser(lexer.tokenize());
        DocumentNode doc = parser.parse();

        HtmlGenerator gen = new HtmlGenerator();
        System.out.println(gen.generate(doc));
        sc.close();
    }
}
