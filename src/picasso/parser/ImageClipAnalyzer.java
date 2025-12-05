package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageClip;

/**
 * Handles parsing of the imageClip function in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageClipAnalyzer extends ImageFunctionAnalyzer {

    @Override
    protected ExpressionTreeNode createImageFunction(Image image,
            ExpressionTreeNode xExpression, ExpressionTreeNode yExpression) {
        return new ImageClip(image, xExpression, yExpression);
    }

    @Override
    protected String getFunctionName() {
        return "imageClip";
    }
}
