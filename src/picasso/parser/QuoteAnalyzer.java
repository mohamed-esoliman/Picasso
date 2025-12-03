package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Quote;
import picasso.parser.tokens.QuoteToken;
import picasso.parser.tokens.Token;

/**
 * Handles parsing quote tokens
 * 
 * @author Mohamed Soliman
 */
public class QuoteAnalyzer implements SemanticAnalyzerInterface {

    /**
     * Generate an expression tree from a stack of tokens containing a QuoteToken
     * 
     * @param tokens A stack of tokens to process
     * @return A Quote expression tree node
     */
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        QuoteToken token = (QuoteToken) tokens.pop();
        String value = token.getValue();
        return new Quote(value);
    }
}
