package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing image tokens (strings representing image filenames)
 * 
 * @author Mohamed Soliman
 */
public class ImageAnalyzer implements SemanticAnalyzerInterface {

    /**
     * Generate an expression tree from a stack of tokens containing an ImageToken
     * 
     * @param tokens A stack of tokens to process
     * @return An Image expression tree node
     */
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        ImageToken token = (ImageToken) tokens.pop();
        String filename = token.getValue();
        return new Image(filename);
    }
}

