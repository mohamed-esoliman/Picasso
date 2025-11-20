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
		
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode param) {
		return new Wrap(param);
	}

}

