package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Abstract base class for functions that operate on images (imageWrap,
 * imageClip, etc.)
 * 
 * @author Mohamed Soliman
 */
public abstract class ImageFunction extends ExpressionTreeNode {

    protected Image image;
    protected ExpressionTreeNode xExpression;
    protected ExpressionTreeNode yExpression;

    /**
     * Constructs an ImageFunction with the specified image and expressions
     *
     * @param image       The image to operate on
     * @param xExpression The x-coordinate expression
     * @param yExpression The y-coordinate expression
     */
    public ImageFunction(Image image, ExpressionTreeNode xExpression, ExpressionTreeNode yExpression) {
        this.image = image;
        this.xExpression = xExpression;
        this.yExpression = yExpression;
    }

    /**
     * Returns the image used by this function
     * 
     * @return the Image object
     */
    public Image getImage() {
        return image;
    }

    /**
     * Returns the x-coordinate expression
     * 
     * @return the x expression
     */
    public ExpressionTreeNode getXExpression() {
        return xExpression;
    }

    /**
     * Returns the y-coordinate expression
     * 
     * @return the y expression
     */
    public ExpressionTreeNode getYExpression() {
        return yExpression;
    }

    /**
     * Returns a string representation of this ImageFunction
     * 
     * @return A string in the format "ClassName("filename", xExpression,
     *         yExpression)"
     */
    @Override
    public String toString() {
        String classname = this.getClass().getName();
        return classname.substring(classname.lastIndexOf(".") + 1)
                + "(\"" + image.getFilename() + "\", " + xExpression + ", " + yExpression + ")";
    }

    /**
     * Checks if this ImageFunction equals another object
     * 
     * @param obj the object to compare with
     * @return true if the ImageFunctions are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageFunction)) {
            return false;
        }

        if (obj.getClass() != this.getClass()) {
            return false;
        }

        ImageFunction other = (ImageFunction) obj;
        return image.equals(other.image)
                && xExpression.equals(other.xExpression)
                && yExpression.equals(other.yExpression);
    }
}
