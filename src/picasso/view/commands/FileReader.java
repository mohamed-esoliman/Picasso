
package picasso.view.commands;

import java.awt.Color;
import java.awt.Dimension;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.swing.JFileChooser;

import picasso.model.Pixmap;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.util.FileCommand;
import picasso.view.ButtonPanel;


/**
 * This class supports reading expressions directly from a file and evaluating them.
 * 
 * @author Kriya Shah
 */
public class FileReader extends FileCommand<Pixmap> {
	
	/** The ButtonPanel object into which the program will read the input from the file. */
	private ButtonPanel buttonPanel;
	
	public static final double DOMAIN_MIN = -1;
	public static final double DOMAIN_MAX = 1;
	
	/**
	 * Constructs a new FileReader object that can read text from a file into a ButtonPanel object
	 * 
	 * @param bp the ButtonPanel object into which the text will be read.
	 */
	public FileReader(ButtonPanel bp) {
		super(JFileChooser.OPEN_DIALOG);
		buttonPanel = bp;
	}
	
	/**
	 * Prompts the user for a file to read from and then inputs the expression from that file into the
	 * ButtonPanel object.
	 * 
	 * @param target unused here because this class does not directly modify the Pixmap.
	 */
	@Override
	public void execute(Pixmap target) {
		String file = getFileName();
		
		//Error handling for if the user presses cancel.
		if (file == null) {
			return;
		}
		
		try {
			String expression = Files.readString(Paths.get(file));
			buttonPanel.setExpressionText(expression);
			
			ExpressionTreeGenerator expTreeGen = new ExpressionTreeGenerator();
			ExpressionTreeNode expr = expTreeGen.makeExpression(expression);
			
			Dimension size = target.getSize();
			for (int imageY = 0; imageY < size.height; imageY++) {
				double evalY = imageToDomainScale(imageY, size.height);
				for (int imageX = 0; imageX < size.width; imageX++) {
					double evalX = imageToDomainScale(imageX, size.width);
					Color pixelColor = expr.evaluate(evalX, evalY).toJavaColor();
					target.setColor(imageX, imageY, pixelColor);
				}
			}
		}
			
		 catch (IOException e) {
			e.printStackTrace();
		}
	}
			
		/**
		 * Convert from image space to domain space.
		 */
		protected double imageToDomainScale(int value, int bounds) {
			double range = DOMAIN_MAX - DOMAIN_MIN;
			return ((double) value / bounds) * range + DOMAIN_MIN;
		}
}
	
