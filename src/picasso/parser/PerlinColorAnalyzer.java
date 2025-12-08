package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinColor;

/**
 * Handles parsing the perlinColor function
 * 
 * @author Mohamed Soliman
 */
public class PerlinColorAnalyzer extends PerlinFunctionAnalyzer {

    @Override
    protected ExpressionTreeNode createPerlinFunction(
            ExpressionTreeNode firstExpression, ExpressionTreeNode secondExpression) {
        return new PerlinColor(firstExpression, secondExpression);
    }
}
