package picasso.parser.language.expressions;

import picasso.parser.IdentifierAnalyzer;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a user-defined variable in the Picasso language.
 * 
 * @author Mohamed Soliman
 */
public class Variable extends ExpressionTreeNode {

	private String name;

	public Variable(String name) {
		this.name = name;
	}

	@Override
	public RGBColor evaluate(double x, double y) {
		
		// We just use the expression that is stored for that variable
		ExpressionTreeNode evaluator = IdentifierAnalyzer.getIdToexpression(this.name);

		RGBColor result = evaluator.evaluate(x, y);
		
		double red = result.getRed();
		double green = result.getGreen();
		double blue = result.getBlue();
		
		return new RGBColor(red, green, blue);
	}

	public String getName() {
		return name;
	}
	
	/**
	 * Returns the string representation of this variable, using its name
	 */
	@Override
	public String toString() {
		return this.getName();
	}
	
	/*
	 * Compares two variables are the same or not using their names
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (!(obj instanceof Variable)) {
			return false;
		}
		
		Variable otherVariable = (Variable) obj;
		return this.getName().equals(otherVariable.getName());
	}
}
