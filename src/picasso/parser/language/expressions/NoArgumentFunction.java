
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a function that takes no arguments.
 * 
 * @author Mohamed Soliman
 */
public abstract class NoArgumentFunction extends ExpressionTreeNode {

	/**
	 * Returns the string representation of the function in the format "<Classname>()".
	 * 
	 * @see java.lang.Object#toString()
	 * @return the string representation of the function.
	 */
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "()";
	}
	
	/**
	 * Checks if the given functions are equal.
	 * 
	 * @return true if they are equal, false if they are not.
	 */
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof NoArgumentFunction)) {
			return false;
		}

		// Make sure the objects are the same type
		if (o.getClass() != this.getClass()) {
			return false;
		}

		return true;
	}

}

