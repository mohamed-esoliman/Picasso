package picasso.parser;

/**
 * Exception for user-facing errors during parsing or evaluation.
 * Provides categorized errors with helpful suggestions.
 * 
 * @author Mohamed Soliman
 */
@SuppressWarnings("serial")
public class PicassoUserException extends RuntimeException {
	
	private final ErrorType errorType;
	private final String suggestion;

	/**
	 * Creates a general error with just a message.
	 * 
	 * @param message the error message
	 */
	public PicassoUserException(String message) {
		this(ErrorType.GENERAL, message, null);
	}

	/**
	 * Creates a typed error with a message.
	 * 
	 * @param errorType the category of error
	 * @param message   the error message
	 */
	public PicassoUserException(ErrorType errorType, String message) {
		this(errorType, message, null);
	}

	/**
	 * Creates a typed error with a message and suggestion.
	 * 
	 * @param errorType  the category of error
	 * @param message    the error message
	 * @param suggestion a helpful suggestion for fixing the error
	 */
	public PicassoUserException(ErrorType errorType, String message, String suggestion) {
		super(formatMessage(errorType, message, suggestion));
		this.errorType = errorType;
		this.suggestion = suggestion;
	}

	/**
	 * Formats the error message for display.
	 */
	private static String formatMessage(ErrorType type, String message, String suggestion) {
		StringBuilder sb = new StringBuilder();
		sb.append(type.getDisplayName()).append(": ").append(message);
		if (suggestion != null && !suggestion.isEmpty()) {
			sb.append(" → ").append(suggestion);
		}
		return sb.toString();
	}

	/**
	 * Returns the type/category of this error.
	 * 
	 * @return the error type
	 */
	public ErrorType getErrorType() {
		return errorType;
	}

	/**
	 * Returns the suggestion for fixing this error, if any.
	 * 
	 * @return the suggestion, or null if none
	 */
	public String getSuggestion() {
		return suggestion;
	}
}
