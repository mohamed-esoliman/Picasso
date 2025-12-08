package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinBW;

/**
 * Handles parsing the perlinBW function
 * 
 * @author Mohamed Soliman
 */
public class PerlinBWAnalyzer extends PerlinFunctionAnalyzer {

    @Override
    protected ExpressionTreeNode createPerlinFunction(
            ExpressionTreeNode firstExpression, ExpressionTreeNode secondExpression) {
        return new PerlinBW(firstExpression, secondExpression);
    }
}
