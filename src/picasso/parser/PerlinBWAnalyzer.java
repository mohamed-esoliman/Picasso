package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinBW;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the perlinBW function
 *
 * @author Mohamed Soliman
 */
public class PerlinBWAnalyzer implements SemanticAnalyzerInterface {

    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        // Remove the function token
        tokens.pop();

        // Parse the second expression
        ExpressionTreeNode secondExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // Parse the first expression
        ExpressionTreeNode firstExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        return new PerlinBW(firstExpression, secondExpression);
    }
}
