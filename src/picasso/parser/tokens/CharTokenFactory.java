package picasso.parser.tokens;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.*;
import picasso.parser.tokens.operations.*;

/**
 * Factory for generating CharToken objects.
 * Ensures that only one instance of each CharToken is created (singleton pattern).
 * 
 * @author Mohamed Soliman
 */
public class CharTokenFactory {

	private static CharToken[] tokenList = new CharToken[256];

	/**
	 * Gets the token represented by this character.
	 * 
	 * @param ch the character value
	 * @return the token represented by this character
	 */
	public static CharToken getToken(int ch) {
		if (tokenList[ch] == null) {
			tokenList[ch] = new CharToken(ch);
		}
		return tokenList[ch];
	}

	static {
		tokenList[CharConstants.LEFT_PAREN] = new LeftParenToken();
		tokenList[CharConstants.RIGHT_PAREN] = new RightParenToken();
		tokenList[CharConstants.LEFT_BRACKET] = new LeftBracketToken();
		tokenList[CharConstants.RIGHT_BRACKET] = new RightBracketToken();
		tokenList[CharConstants.COMMA] = new CommaToken();
		tokenList[CharConstants.PLUS] = new PlusToken();
		tokenList[CharConstants.STAR] = new TimesToken();
		tokenList[CharConstants.MINUS] = new MinusToken();
		tokenList[CharConstants.SLASH] = new DivideToken();
		tokenList[CharConstants.MOD] = new ModuloToken();
		tokenList[CharConstants.CARET] = new ExponentiateToken();
		tokenList[CharConstants.BANG] = new NegationToken();
		tokenList[CharConstants.EQUAL] = new AssignmentToken();
	}
}
