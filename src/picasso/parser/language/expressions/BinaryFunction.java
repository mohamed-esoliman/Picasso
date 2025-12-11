
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a function that takes two arguments.
 * 
 * @author Mohamed Soliman
 */
public abstract class BinaryFunction extends ExpressionTreeNode {
	
	ExpressionTreeNode paramLeft;
	ExpressionTreeNode paramRight;

	/**
	 * The constructor.
	 * 
	 * @param left the left parameter
	 * @param right the right parameter
	 */
	public BinaryFunction(ExpressionTreeNode left, ExpressionTreeNode right) {
		paramLeft = left;
		paramRight = right;
	}
	
	/**
	 * Returns the string representation of the function in the format "<ClassName>:
	 * <leftParameter>, <rightParameter>"
	 * 
	 * @see java.lang.Object#toString()
	 * @return the string representation of the function.
	 */
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + paramLeft + ", " + paramRight + ")";
	}
	
	/**
	 * Checks to see if two binary objects are equal.
	 * 
	 * @param o the object with which to compare.
	 * @return true if the objects are equal, false otherwise.
	 */
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof BinaryFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		BinaryFunction bf = (BinaryFunction) o;

		// check if their parameters are equal
		if (!this.paramLeft.equals(bf.paramLeft)) {
			return false;
		}
		
		if (!this.paramRight.equals(bf.paramRight)) {
			return false;
		}
		
		return true;
	}

}
