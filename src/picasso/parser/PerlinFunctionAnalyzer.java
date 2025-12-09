package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract base class for parsing Perlin noise functions
 * 
 * @author Mohamed Soliman
 */
public abstract class PerlinFunctionAnalyzer implements SemanticAnalyzerInterface {

    /**
     * Parses tokens into a Perlin function expression
     * 
     * @param tokens A stack of tokens in postfix order
     * @return An ExpressionTreeNode representing the parsed Perlin function
     */
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        // Remove the function token
        tokens.pop();

        // Parse the second expression
        ExpressionTreeNode secondExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // Parse the first expression
        ExpressionTreeNode firstExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        return createPerlinFunction(firstExpression, secondExpression);
    }

    /**
     * Creates the specific Perlin function expression node
     * 
     * @param firstExpression  the first expression parameter
     * @param secondExpression the second expression parameter
     * @return The ExpressionTreeNode for this Perlin function
     */
    protected abstract ExpressionTreeNode createPerlinFunction(
            ExpressionTreeNode firstExpression, ExpressionTreeNode secondExpression);
}
