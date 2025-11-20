package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the clamp function.
 * 
 * @author Christian
 * 
 */
public class CeilAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Ceil(paramETN);
	}

}