package picasso.view.commands;

import java.awt.Color;
import java.awt.Dimension;

import picasso.model.Pixmap;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.util.Command;
import picasso.view.ButtonPanel;
import picasso.parser.PicassoUserException;

/**
 * Evaluate an expression for each pixel in a image.
 * 
 * @author Robert C Duvall
 * @author Sara Sprenkle
 * @author Christian Hindsberg
 */
public class Evaluator implements Command<Pixmap> {
	public static final double DOMAIN_MIN = -1;
	public static final double DOMAIN_MAX = 1;

	private ButtonPanel buttonPanel;

	public Evaluator(ButtonPanel buttonPanel) {
		this.buttonPanel = buttonPanel;
	}

	/**
	 * Evaluate an expression for each point in the image.
	 */
	public void execute(Pixmap target) {
		
		// Refresh the error panel from previous errors
		buttonPanel.getStatusLabel().setText(" ");
		
		try {
			// create the expression to evaluate just once
			ExpressionTreeNode expr = createExpression();

			// If the evaluated expression is empty (in case its just comment), we skip it
			if (expr == null) {
				return;
			}

			// evaluate it for each pixel
			Dimension size = target.getSize();
			for (int imageY = 0; imageY < size.height; imageY++) {
				double evalY = imageToDomainScale(imageY, size.height);
				for (int imageX = 0; imageX < size.width; imageX++) {
					double evalX = imageToDomainScale(imageX, size.width);
					Color pixelColor = expr.evaluate(evalX, evalY).toJavaColor();
					target.setColor(imageX, imageY, pixelColor);
				}
			}
			buttonPanel.addToHistory(buttonPanel.getExpressionText());

		} catch (PicassoUserException e) {
			buttonPanel.displayError(e.getMessage());
		}
	}

	/**
	 * Convert from image space to domain space.
	 */
	protected double imageToDomainScale(int value, int bounds) {
		double range = DOMAIN_MAX - DOMAIN_MIN;
		return ((double) value / bounds) * range + DOMAIN_MIN;
	}

	/**
	 * 
	 * A place holder for a more interesting way to build the expression.
	 */
	private ExpressionTreeNode createExpression() {
		// Note, when you're testing, you can use the ExpressionTreeGenerator to
		// generate expression trees from strings, or you can create expression
		// objects directly (as in the commented statement below).

		String test = buttonPanel.getExpressionText();
		// String test = "x + y";

		// If we have empty text, throw a user exception
		if (test.strip().length() == 0) {
			throw new PicassoUserException("Expression can not be empty");
		}

		ExpressionTreeGenerator expTreeGen = new ExpressionTreeGenerator();
		return expTreeGen.makeExpression(test);

		// return new Multiply( new X(), new Y() );
	}

}
