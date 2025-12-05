package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Abstract base class for parsing functions that operate on images (imageWrap,
 * imageClip, etc.)
 * 
 * @author Mohamed Soliman
 */
public abstract class ImageFunctionAnalyzer implements SemanticAnalyzerInterface {

    /**
     * Parses tokens into an image function expression
     * 
     * @param tokens A stack of tokens in postfix order
     * @return An ExpressionTreeNode representing the parsed image function
     */
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        // Remove the function token
        tokens.pop();

        // Parse the y expression
        ExpressionTreeNode yExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // Parse the x expression
        ExpressionTreeNode xExpression = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // The next token should be an ImageToken containing the filename
        if (tokens.peek() instanceof ImageToken) {
            ExpressionTreeNode imageNode = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
            Image img = (Image) imageNode;
            return createImageFunction(img, xExpression, yExpression);
        } else {
            throw new PicassoUserException(
                    getFunctionName() + " expects a quoted image filename as the first parameter");
        }
    }

    /**
     * Creates the specific image function expression node
     * 
     * @param image       The image to operate on
     * @param xExpression The x-coordinate expression
     * @param yExpression The y-coordinate expression
     * @return The ExpressionTreeNode for this image function
     */
    protected abstract ExpressionTreeNode createImageFunction(Image image,
            ExpressionTreeNode xExpression, ExpressionTreeNode yExpression);

    /**
     * Returns the name of this function for error messages.
     * 
     * @return The function name (e.g., "imageWrap", "imageClip")
     */
    protected abstract String getFunctionName();
}
