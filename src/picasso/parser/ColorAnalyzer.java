package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.tokens.ColorToken;
import picasso.parser.tokens.Token;

/**
 * Semantic analyzer for RGB color tokens.
 * 
 * @author Mohamed Soliman
 */
public class ColorAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		Token t = tokens.pop();
		if (!(t instanceof ColorToken)) {
			throw new PicassoUserException("Expected a color");
		}
		ColorToken ct = (ColorToken) t;
		return new RGBColor(ct.getRed(), ct.getGreen(), ct.getBlue());
	}
}
