package picasso.parser;

import java.util.Stack;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing of the imageClip function in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageClipAnalyzer implements SemanticAnalyzerInterface {

    /**
     * Parses tokens into an ImageClip expression
     * 
     * @param tokens A stack of tokens to be parsed
     * @return An ExpressionTreeNode representing the parsed ImageClip expression
     */
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        // Remove the ImageClipToken
        tokens.pop();

        // Parse the y expression
        ExpressionTreeNode yExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
        // Parse the x expression
        ExpressionTreeNode xExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // The next token should be an ImageToken containing the filename
        if (tokens.peek() instanceof ImageToken) {
            ExpressionTreeNode imageNode = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
            Image img = (Image) imageNode;
            return new ImageClip(img, xExpression, yExpression);
        } else {
            throw new PicassoUserException("imageClip expects a quoted image filename as the first parameter");
        }
    }
}
