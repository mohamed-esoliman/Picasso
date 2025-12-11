package picasso.util;

/**
 * An abstract command interface that operates on some target object.
 * 
 * @author Mohamed Soliman
 */
public interface Command<T> {
	/**
	 * Implementations determine how to update the given target object
	 */
	public void execute(T target);
}
