package picasso.parser;

/**
 * Categories of errors that can occur in Picasso.
 * Used to provide more specific error messages and suggestions.
 * 
 * @author Mohamed Soliman
 */
public enum ErrorType {
	
	/** Syntax error in expression (mismatched parentheses, invalid tokens) */
	SYNTAX("Syntax Error"),
	
	/** Semantic error (undefined variable, type mismatch) */
	SEMANTIC("Semantic Error"),
	
	/** File-related error (file not found, cannot read) */
	FILE("File Error"),
	
	/** Invalid function argument (wrong number of args, invalid values) */
	ARGUMENT("Argument Error"),
	
	/** Color-related error (out of range values) */
	COLOR("Color Error"),
	
	/** Image-related error (cannot load, invalid path) */
	IMAGE("Image Error"),
	
	/** General/unknown error */
	GENERAL("Error");
	
	private final String displayName;
	
	ErrorType(String displayName) {
		this.displayName = displayName;
	}
	
	/**
	 * Returns the user-friendly display name for this error type.
	 * 
	 * @return the display name
	 */
	public String getDisplayName() {
		return displayName;
	}
}

