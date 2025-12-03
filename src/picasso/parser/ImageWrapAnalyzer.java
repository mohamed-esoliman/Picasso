package picasso.parser;

import java.util.Stack;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.tokens.QuoteToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing of the imageWrap function in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageWrapAnalyzer implements SemanticAnalyzerInterface {

    /**
     * Parses tokens into an ImageWrap expression
     * 
     * @param tokens A stack of tokens to be parsed
     * @return An ExpressionTreeNode representing the parsed ImageWrap expression
     */
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        // Remove the ImageWrapToken
        tokens.pop();

        // Parse the y expression
        ExpressionTreeNode yExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
        // Parse the x expression
        ExpressionTreeNode xExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // The next token should be a QuoteToken containing the filename
        if (tokens.peek() instanceof QuoteToken) {
            ExpressionTreeNode quote = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
            Image img = new Image(quote);
            return new ImageWrap(img, xExpression, yExpression);
        } else {
            throw new PicassoUserException("imageWrap expects a QuoteToken as the first parameter");
        }
    }
}
