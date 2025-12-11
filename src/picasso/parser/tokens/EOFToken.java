package picasso.parser.tokens;

/**
 * Represents an end-of-file token.
 * Uses the singleton pattern since only one instance is needed.
 * 
 * @author Mohamed Soliman
 */
public class EOFToken extends Token {

	private static EOFToken ourInstance;

	/**
	 * @return an EOFToken (singleton)
	 */
	public static EOFToken getInstance() {
		if (ourInstance == null) {
			ourInstance = new EOFToken();
		}
		return ourInstance;
	}

	private EOFToken() {
		super("End of File");
	}

	/**
	 * @return true of o is an EOFToken, else return false
	 */
	public boolean equals(Object o) {
		if (!(o instanceof EOFToken)) {
			return false;
		}
		return true;
	}

	@Override
	public boolean isConstant() {
		return false;
	}

	@Override
	public boolean isFunction() {
		return false;
	}

}
