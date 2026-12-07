package com.eriux.calculator;

import java.util.ArrayList;
import java.util.List;

public class Lexer {
	private List<Token> tokens = new ArrayList<>();
	private String expr;
	private int current = 0;

	public List<Token> scanExpr(String expr) {
		this.expr = expr;
		current = 0;
		tokens.clear();
		while (!isAtEnd()) {
			scanToken();
		}
		return tokens;
	}

	private void scanToken() {
		char c = advance();
		switch (c) {
			case '(', ')' -> tokens.add(new Token(c, Type.PARENTHESES));
			case '/', '*', '-', '+', '%', '^' -> tokens.add(new Token(c, Type.OPERATOR));
			case '.', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' -> scanNumber(c);
			case '\n' -> { break; }
			default -> throw new IllegalArgumentException("Invalid Operator " + c);
		}
	}

	private void scanNumber(char ch) {
		StringBuilder buffer = new StringBuilder();
		boolean isDouble = false;
		buffer.append(ch);
		
		while (!isAtEnd() && (Character.isDigit(peek()) || peek() == '.')) {	
			char c = advance();
			if (isDouble && c == '.') {
				throw new IllegalArgumentException("Invalid Decimal");
			} else if (c == '.') {
				buffer.append(c);
				isDouble = true;
			} else if (Character.isDigit(c)) {
				buffer.append(c);
			}
		}
		
		tokens.add(new Token(buffer.toString(), Type.LITERAL));
	}

	private char advance() {
		if (isAtEnd()) return '\0';
		char c = expr.charAt(current);
		current++;
		return c;
	}
	
	private boolean isAtEnd() {
		return current >= expr.length();
	}

	private char peek() {
		if (isAtEnd()) return '\0';
		return expr.charAt(current);
	}

	private char peekNext() {
		if (current + 1 >= expr.length()) return '\0';
		return expr.charAt(current + 1);
	}
}
