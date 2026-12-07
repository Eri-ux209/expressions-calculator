package com.eriux.calculator;

import java.util.Scanner;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
		Lexer lexer = new Lexer();
		Parser parser = new Parser();
		Scanner scanner = new Scanner(System.in);

		System.out.println("CLI Calculator");
		System.out.println("Supported Operations: +, -, /, *, %, ^");
		System.out.println("Type exit to quit");

		String expression = null;
		double result = 0;
		
		while (true) {
			System.out.print(">> ");
			expression = scanner.nextLine();

			if (expression.trim().equalsIgnoreCase("exit")) {
				scanner.close();
				break;
			} else {
				try {
					List<Token> tokens = lexer.scanExpr(expression);
					result = parser.parse(tokens);
				} catch (RuntimeException e) {
					System.out.println(e.getMessage());
					continue;
				}
				System.out.println(result);
			}
		}
    }
}
