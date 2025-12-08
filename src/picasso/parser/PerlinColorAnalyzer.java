package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the perlinColor function
 * 
 * @author Mohamed Soliman
 */
public class PerlinColorAnalyzer implements SemanticAnalyzerInterface {

    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        // Remove the function token
        tokens.pop();

        // Parse the second expression
        ExpressionTreeNode secondExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // Parse the first expression
        ExpressionTreeNode firstExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        return new PerlinColor(firstExpression, secondExpression);
    }
}
