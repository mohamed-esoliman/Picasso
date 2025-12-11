package picasso.model;

import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.*;

/**
 * Represents an image as a pixel map that supports manipulation.
 * 
 * <p>
 * This class provides functionality for reading, writing, and manipulating
 * images pixel by pixel. It supports common image formats like GIF and JPG.
 * </p>
 * 
 * @author Mohamed Soliman
 */
public class Pixmap {
	public static final Dimension DEFAULT_SIZE = new Dimension(300, 300);
	public static final Color DEFAULT_COLOR = Color.BLACK;
	public static final String DEFAULT_NAME = "Picasso";

	private String myFileName;
	private BufferedImage myImage;
	private Dimension mySize;

	/**
	 * Create a default pixmap (300x300 black)
	 */
	public Pixmap() {
		this(DEFAULT_SIZE.width, DEFAULT_SIZE.height, DEFAULT_COLOR);
	}

	/**
	 * Create a black pixmap with given size
	 */
	public Pixmap(Dimension size) {
		this(size.width, size.height, DEFAULT_COLOR);
	}

	/**
	 * Create a black pixmap with given width and height
	 */
	public Pixmap(int width, int height) {
		this(width, height, DEFAULT_COLOR);
	}

	/**
	 * Create a pixmap with given width and height and filled with given initial
	 * color
	 */
	public Pixmap(int width, int height, Color color) {
		createImage(width, height, color);
	}

	/**
	 * Create this image as a copy of the given image
	 */
	public Pixmap(Pixmap other) {
		myFileName = other.myFileName;
		mySize = other.getSize();
		myImage = copyImage(mySize, mySize, other.myImage);
	}

	/**
	 * Create a pixmap from the given local file
	 * 
	 * @param fileName complete pathname of local file
	 */
	public Pixmap(String fileName) {
		if (fileName == null) {
			createImage(DEFAULT_SIZE.width, DEFAULT_SIZE.height, DEFAULT_COLOR);
		} else {
			read(fileName);
		}
	}

	/**
	 * Returns the name of the image
	 * 
	 * @return the name of the image
	 */
	public String getName() {
		int index = myFileName.lastIndexOf(File.separator);
		if (index >= 0)
			return myFileName.substring(index + 1);
		else
			return myFileName;
	}

	/**
	 * Determine if the given (x,y) coordinate is within the bounds of this image.
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return true if the given (x,y) coordinate is within the bounds of this
	 *         image.
	 */
	public boolean isInBounds(int x, int y) {
		return (0 <= x && x < mySize.width) && (0 <= y && y < mySize.height);
	}

	public Dimension getSize() {
		return new Dimension(mySize);
	}

	/**
	 * Returns the color of the pixel at the given (x,y) coordinate if the
	 * coordinate is within the bounds of the image; otherwise returns the default
	 * color
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return the color of the pixel at the given (x,y) coordinate if the
	 *         coordinate is within the bounds of the image; otherwise returns the
	 *         default color
	 */
	public Color getColor(int x, int y) {
		if (isInBounds(x, y))
			return new Color(myImage.getRGB(x, y));
		else
			return DEFAULT_COLOR;
	}

	public void setColor(int x, int y, Color value) {
		if (isInBounds(x, y)) {
			myImage.setRGB(x, y, value.getRGB());
		}
	}

	public void setSize(Dimension size) {
		setSize(size.width, size.height);
	}

	/**
	 * Changes the size of the image to the given width and height.
	 * 
	 * @param width  the new width of the image
	 * @param height the new height of the image
	 */
	public void setSize(int width, int height) {
		if (width != mySize.width || height != mySize.height) {
			Dimension newSize = new Dimension(width, height);
			if (width > mySize.width || height > mySize.height) {
				myImage = copyImage(mySize, newSize, myImage);
			} else {
				myImage = myImage.getSubimage(0, 0, width, height);
			}
			mySize = newSize;
		}
	}

	/**
	 * Read the image named by fileName
	 * 
	 * @param fileName the name of the image file to be read in
	 */
	public void read(String fileName) {
		
		// Fallback to previous image on error
		BufferedImage myImageCopy = copyImage(mySize, mySize, myImage);
		
		try {
			myFileName = fileName;
			myImage = ImageIO.read(new File(myFileName));
			mySize = new Dimension(myImage.getWidth(), myImage.getHeight());
		} catch (Exception e) {
			// Recover to previous state
			myImage = myImageCopy;
			mySize = new Dimension(myImage.getWidth(), myImage.getHeight());
			
			// Extract filename for clearer error message
			int lastSlash = Math.max(fileName.lastIndexOf('/'), fileName.lastIndexOf('\\'));
			String baseName = lastSlash >= 0 ? fileName.substring(lastSlash + 1) : fileName;
			picasso.view.Frame.getButtonPanel().displayError("Could not open image: " + baseName);
		}
	}

	/**
	 * Write the current image to a file as a jpg.
	 * 
	 * @param fileName the name of the file to write the image to
	 * @return true if the write was successful, false otherwise
	 */
	public boolean write(String fileName) {
		try {
			// Ensure filename has an extension
			String outputFile = fileName;
			if (!fileName.toLowerCase().endsWith(".jpg") && 
				!fileName.toLowerCase().endsWith(".jpeg") &&
				!fileName.toLowerCase().endsWith(".png")) {
				outputFile = fileName + ".jpg";
			}
			
			// Determine format from extension
			String format = "jpg";
			if (outputFile.toLowerCase().endsWith(".png")) {
				format = "png";
			}
			
			ImageIO.write(myImage, format, new File(outputFile));
			return true;
		} catch (IOException e) {
			int lastSlash = Math.max(fileName.lastIndexOf('/'), fileName.lastIndexOf('\\'));
			String baseName = lastSlash >= 0 ? fileName.substring(lastSlash + 1) : fileName;
			picasso.view.Frame.getButtonPanel().displayError("Could not save image: " + baseName);
			return false;
		}
	}

	public void paint(Graphics pen) {
		pen.drawImage(myImage, 0, 0, mySize.width, mySize.height, null);
	}

	private void createImage(int width, int height, Color color) {
		myFileName = DEFAULT_NAME;
		myImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		mySize = new Dimension(width, height);
		for (int i = 0; i < width; i++) {
			for (int j = 0; j < height; j++) {
				setColor(i, j, color);
			}
		}
	}

	private BufferedImage copyImage(Dimension from, Dimension to, BufferedImage original) {
		int[] data = new int[from.width * from.height];
		original.getRGB(0, 0, from.width, from.height, data, 0, from.width);

		BufferedImage result = new BufferedImage(to.width, to.height, BufferedImage.TYPE_INT_RGB);
		result.setRGB(0, 0, from.width, from.height, data, 0, from.width);
		return result;
	}
}
