package picasso.parser.tokens;

import java.io.IOException;
import java.io.StreamTokenizer;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import picasso.parser.ErrorType;
import picasso.parser.PicassoUserException;
import picasso.parser.language.BuiltinFunctionsReader;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.RightBracketToken;

/**
 * Looks at a generic token and creates the appropriate token type.
 * 
 * @author Mohamed Soliman
 */
public class TokenFactory {
	private static Map<String, Token> tokenNameToToken = new HashMap<String, Token>();

	static {
		initBuiltinFunctionTokenMappings();
	}

	public static Token parse(StreamTokenizer tokenizer) {
		try {
			int result = tokenizer.nextToken();

			switch (result) {
				case StreamTokenizer.TT_EOF:
					return EOFToken.getInstance();
				case StreamTokenizer.TT_NUMBER:
					return new NumberToken(tokenizer.nval);
				case StreamTokenizer.TT_WORD:

					Token t = tokenNameToToken.get(tokenizer.sval);

					// If there is no token with a function name, the token must be
					// an identifier
					if (t == null) {
						return new IdentifierToken(tokenizer.sval);
					}
					return t;
				case '[':
					// parse a color token if it starts with a [
					return parseColorToken(tokenizer);
				case '"':
					// Handle quoted strings (image filenames)
					return new ImageToken(tokenizer.sval);
				default:
					Token ct = CharTokenFactory.getToken(result);

					return ct;
			}

		} catch (IOException io) {
			throw new PicassoUserException(ErrorType.FILE, 
					"Error reading input",
					"Check that the expression is properly formatted");
		}
	}

	/**
	 * Parse a ColorToken
	 * 
	 * @param tokenizer
	 * @return
	 */
	private static ColorToken parseColorToken(StreamTokenizer tokenizer) {
		Token r = parse(tokenizer);
		if (!(r instanceof NumberToken)) {
			throw new PicassoUserException(ErrorType.COLOR, 
					"Expected a number for red value",
					"Color format: [red, green, blue] where each is a number in [-1, 1]");
		}

		Token comma = parse(tokenizer);
		if (!(comma instanceof CommaToken)) {
			throw new PicassoUserException(ErrorType.COLOR, 
					"Expected comma after red value",
					"Color format: [red, green, blue]");
		}

		Token g = parse(tokenizer);
		if (!(g instanceof NumberToken)) {
			throw new PicassoUserException(ErrorType.COLOR, 
					"Expected a number for green value",
					"Color format: [red, green, blue] where each is a number in [-1, 1]");
		}
		comma = parse(tokenizer);
		if (!(comma instanceof CommaToken)) {
			throw new PicassoUserException(ErrorType.COLOR, 
					"Expected comma after green value",
					"Color format: [red, green, blue]");
		}

		Token b = parse(tokenizer);
		if (!(b instanceof NumberToken)) {
			throw new PicassoUserException(ErrorType.COLOR, 
					"Expected a number for blue value",
					"Color format: [red, green, blue] where each is a number in [-1, 1]");
		}

		Token rightBracket = parse(tokenizer);
		if (!(rightBracket instanceof RightBracketToken)) {
			throw new PicassoUserException(ErrorType.COLOR, 
					"Expected closing bracket ']'",
					"Color format: [red, green, blue]");
		}

		NumberToken red = (NumberToken) r;
		NumberToken green = (NumberToken) g;
		NumberToken blue = (NumberToken) b;

		StringBuilder errorMsg = new StringBuilder();

		if (!ColorToken.isValidValue(red.value())) {
			errorMsg.append("Red value ").append(red.value()).append(" is out of range. ");
		}
		if (!ColorToken.isValidValue(green.value())) {
			errorMsg.append("Green value ").append(green.value()).append(" is out of range. ");
		}
		if (!ColorToken.isValidValue(blue.value())) {
			errorMsg.append("Blue value ").append(blue.value()).append(" is out of range.");
		}
		
		if (errorMsg.length() > 0) {
			throw new PicassoUserException(ErrorType.COLOR, 
					errorMsg.toString().trim(),
					"Color values must be in range [-1, 1]");
		}

		return new ColorToken(red.value(), green.value(), blue.value());
	}

	/**
	 * Add the built-in functions as tokens
	 */
	private static void initBuiltinFunctionTokenMappings() {
		String functionTokenPackage = "picasso.parser.tokens.functions.";
		List<String> functionsList = BuiltinFunctionsReader.getFunctionsList();

		for (String function : functionsList) {
			String functionForToken = capitalize(function);
			String tokenName = functionTokenPackage + functionForToken + "Token";
			Class<?> tokenClass = null;
			Token t = null;
			try {
				tokenClass = Class.forName(tokenName);
				t = (Token) tokenClass.getDeclaredConstructor().newInstance();
				tokenNameToToken.put(function, t);
			} catch (ClassNotFoundException e) {
				throw new PicassoUserException(ErrorType.GENERAL, 
						"Function token not found: " + function,
						"This may be a configuration error");
			} catch (InstantiationException | IllegalAccessException | IllegalArgumentException 
					| InvocationTargetException | NoSuchMethodException | SecurityException e) {
				throw new PicassoUserException(ErrorType.GENERAL, 
						"Could not create token for function: " + function,
						"This may be a configuration error");
			}
		}

	}

	/**
	 * Capitalizes the first letter in the string
	 * 
	 * @param s - string to be capitalized
	 * @return the string capitalized
	 */
	public static String capitalize(String s) {
		if (s.length() == 0)
			return s;
		return s.substring(0, 1).toUpperCase() + s.substring(1);
	}

}
