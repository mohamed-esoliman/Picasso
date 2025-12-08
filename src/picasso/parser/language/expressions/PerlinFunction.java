package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Abstract base class for Perlin noise functions
 * 
 * @author Mohamed Soliman
 */
public abstract class PerlinFunction extends ExpressionTreeNode {

    protected ExpressionTreeNode firstExpression;
    protected ExpressionTreeNode secondExpression;

    /**
     * Creates a PerlinFunction with two parameter expressions
     * 
     * @param firstExpression  the first expression parameter
     * @param secondExpression the second expression parameter
     */
    public PerlinFunction(ExpressionTreeNode firstExpression, ExpressionTreeNode secondExpression) {
        this.firstExpression = firstExpression;
        this.secondExpression = secondExpression;
    }

    /**
     * Returns the first expression parameter
     * 
     * @return the first expression
     */
    public ExpressionTreeNode getFirstExpression() {
        return firstExpression;
    }

    /**
     * Returns the second expression parameter
     * 
     * @return the second expression
     */
    public ExpressionTreeNode getSecondExpression() {
        return secondExpression;
    }

    /**
     * Returns a string representation of this Perlin function
     * 
     * @return a string in the format "FunctionName(firstExpression,
     *         secondExpression)"
     */
    @Override
    public String toString() {
        String classname = this.getClass().getName();
        return classname.substring(classname.lastIndexOf(".") + 1) + "(" + firstExpression + ", " + secondExpression
                + ")";
    }

    /**
     * Checks if this Perlin function equals another object
     * 
     * @param obj the object to compare with
     * @return true if the expressions are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PerlinFunction other = (PerlinFunction) obj;
        return firstExpression.equals(other.firstExpression)
                && secondExpression.equals(other.secondExpression);
    }
}
