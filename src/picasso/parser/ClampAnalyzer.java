package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the clamp function.
 * 
 * @author Kidus Tegene 
 * 
 */
public class ClampAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Clamp(paramETN);
	}

}
