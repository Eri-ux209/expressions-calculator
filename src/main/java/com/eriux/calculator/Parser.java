package com.eriux.calculator;

import java.util.List;

public class Parser {
	private static final String OPS = "+-*/%^";
	private List<Token> tokens;
	private int current = 0;

	public double parse(List<Token> tokens) throws ArithmeticException {
		this.tokens = tokens;
		this.current = 0;
		double result = parseExpr(0);
		if (!isAtEnd()) throw new IllegalArgumentException("Token inesperado: " + peek().value());
		return result;
	}

	private double parseExpr(int minPrec) {
	    double left = parseLit();
	    while (true) {
	        Token op = peek();
	        if (op == Token.EOE 
				|| !(op.value() instanceof Character c)
	            || OPS.indexOf(c) < 0) break;
			
	        int prec = getPrecedence(op);
			
	        if (prec < minPrec) break;
			
	        advance();
	    	double right = parseExpr(c == '^' ? prec : prec + 1);
	        left = switch (c) {
	            case '+' -> left + right;
	            case '-' -> left - right;
	            case '*' -> left * right;
				case '^' -> Math.pow(left, right);
				case '%', '/'  -> {
					if (right == 0.0) throw new ArithmeticException("Zero division NOT possible!");
					yield c == '%' ? left % right : left / right;
				}
				default -> throw new IllegalStateException("Operador inesperado: " + c);
	        };
	    }
	    return left;
	}

	private int getPrecedence(Token operator) {
		return switch ((char)operator.value()) {
			case '+', '-' -> 1;
			case '/', '*', '%' -> 2;
			case '^' -> 3;
			default -> 0;
		};
	}

	private double parseLit() {
    	Token tk = advance();
		if (tk == Token.EOE) throw new IllegalArgumentException("Expressão incompleta");
    	if (tk.value() instanceof Character c) {
			if (c == '-') return -parseLit();
			if (c == '+') return +parseLit();
			if (c == '(') {
            	double v = parseExpr(0);
            	Token close = advance();
            	if (!(close.value() instanceof Character ch) || ch != ')')
                	throw new IllegalArgumentException("')' esperado");
            	return v;
        	}
			throw new IllegalArgumentException("Token inesperado: " + c);
		}
		try {
        	return Double.parseDouble((String) tk.value());
   		} catch (NumberFormatException e) {
        	throw new IllegalArgumentException("Número inválido: " + tk.value());
    	}
	}

	private Token peek() {
		return isAtEnd() ? Token.EOE : tokens.get(current);
	}

	private boolean isAtEnd() {
		return current >= tokens.size();
	}

	private Token advance() {
		if (isAtEnd()) return Token.EOE;
		Token tk = tokens.get(current);
		current++;
		return tk;
	}
}
