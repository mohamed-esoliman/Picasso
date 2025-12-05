package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageWrap;

/**
 * Handles parsing of the imageWrap function in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageWrapAnalyzer extends ImageFunctionAnalyzer {

    @Override
    protected ExpressionTreeNode createImageFunction(Image image,
            ExpressionTreeNode xExpression, ExpressionTreeNode yExpression) {
        return new ImageWrap(image, xExpression, yExpression);
    }

    @Override
    protected String getFunctionName() {
        return "imageWrap";
    }
}
