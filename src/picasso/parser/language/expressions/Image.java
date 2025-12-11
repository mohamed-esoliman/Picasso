package picasso.parser.language.expressions;

import picasso.parser.ErrorType;
import picasso.parser.language.ExpressionTreeNode;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.*;
import picasso.parser.PicassoUserException;

/**
 * Represents an image in the Picasso language.
 * This class loads an image from a file and provides a method to evaluate
 * colors at specific coordinates.
 * 
 * @author Mohamed Soliman
 */
public class Image extends ExpressionTreeNode {

    private String filename;
    private BufferedImage image;

    /**
     * Constructs an Image object from a filename string.
     * The image is loaded from the images/ directory.
     * 
     * @param filename The name of the image file to load
     */
    public Image(String filename) {
        this.filename = filename;
        try {
            // Try to load from images/ directory
            File file = new File("images/" + filename);
            
            if (!file.exists()) {
                throw new PicassoUserException(ErrorType.IMAGE, 
                        "Image file not found: " + filename,
                        "Place image files in the images/ directory");
            }
            
            this.image = ImageIO.read(file);

            if (this.image == null) {
                throw new PicassoUserException(ErrorType.IMAGE, 
                        "Could not decode image: " + filename,
                        "Supported formats: PNG, JPG, GIF, BMP");
            }
        } catch (IOException e) {
            throw new PicassoUserException(ErrorType.IMAGE, 
                    "Error loading image: " + filename,
                    "Check that the file exists and is readable");
        }
    }

    /**
     * Gets the filename of this image.
     * 
     * @return the filename
     */
    public String getFilename() {
        return filename;
    }

    /**
     * Gets the BufferedImage object.
     * 
     * @return the BufferedImage
     */
    public BufferedImage getBufferedImage() {
        return image;
    }

    /**
     * Scales a value from the range [-1, 1] to an integer pixel coordinate.
     * 
     * @param value The value in the range [-1, 1]
     * @param size  The width or height of the image
     * @return The scaled pixel coordinate
     */
    public static int scale(double value, int size) {
        // Maps [-1, 1] to [0, size-1]
        return (int) (((value + 1) / 2) * (size - 1));
    }

    /**
     * Evaluates the image at a specific (x, y) coordinate and returns the RGB color.
     * 
     * @param x The x-coordinate in the range [-1, 1]
     * @param y The y-coordinate in the range [-1, 1]
     * @return The RGB color at the specified coordinates
     */
    @Override
    public RGBColor evaluate(double x, double y) {
        // Scale the x and y coordinates to the image's width and height
        int xPixel = scale(x, image.getWidth());
        int yPixel = scale(y, image.getHeight());

        return new RGBColor(new Color(image.getRGB(xPixel, yPixel)));
    }

    /**
     * Returns a string representation of this Image.
     * 
     * @return A string in the format "Image(filename)"
     */
    @Override
    public String toString() {
        return "Image(" + filename + ")";
    }

    /**
     * Checks if this Image equals another object.
     * 
     * @param obj the object to compare with
     * @return true if the images are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image other = (Image) obj;
        return filename.equals(other.filename);
    }
}
