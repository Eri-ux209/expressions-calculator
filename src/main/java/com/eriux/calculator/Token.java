package com.eriux.calculator;

public record Token(Object value, Type type) {
	public static final Token EOE = new Token(null, Type.EOE);
}
