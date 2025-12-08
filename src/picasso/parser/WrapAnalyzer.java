package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Wrap;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the wrap function.
 * 
 * @author Mohamed Soliman
 */
public class WrapAnalyzer extends UnaryFunctionAnalyzer {
		
	/**
	 * Specifies how to generate a new node for wrap unary function
	 * 
	 * @param paramETN the inside expression
	 * @return a node containing this function applied to the input
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode param) {
		return new Wrap(param);
	}

}

