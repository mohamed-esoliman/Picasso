package picasso.view.commands;

import java.awt.Color;
import java.awt.Dimension;

import picasso.model.Pixmap;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.PicassoUserException;
import picasso.parser.language.ExpressionTreeNode;
import picasso.util.Command;
import picasso.view.ButtonPanel;

/**
 * Evaluates an expression for each pixel in an image.
 * 
 * @author Mohamed Soliman
 */
public class Evaluator implements Command<Pixmap> {

	public static final double DOMAIN_MIN = -1;
	public static final double DOMAIN_MAX = 1;

	private ButtonPanel buttonPanel;

	/**
	 * Creates an Evaluator with the given button panel.
	 * 
	 * @param buttonPanel the panel containing the expression input
	 */
	public Evaluator(ButtonPanel buttonPanel) {
		this.buttonPanel = buttonPanel;
	}

	/**
	 * Evaluates the expression for each pixel in the image.
	 * 
	 * @param target the Pixmap to render the expression onto
	 */
	@Override
	public void execute(Pixmap target) {
		buttonPanel.clearStatus();

		long startTime = System.currentTimeMillis();

		try {
			ExpressionTreeNode expr = createExpression();

			if (expr == null) {
				return;
			}

			Dimension size = target.getSize();
			for (int imageY = 0; imageY < size.height; imageY++) {
				double evalY = imageToDomainScale(imageY, size.height);
				for (int imageX = 0; imageX < size.width; imageX++) {
					double evalX = imageToDomainScale(imageX, size.width);
					Color pixelColor = expr.evaluate(evalX, evalY).toJavaColor();
					target.setColor(imageX, imageY, pixelColor);
				}
			}

			// Show success notification with timing
			long duration = System.currentTimeMillis() - startTime;
			String exprText = buttonPanel.getExpressionText();
			buttonPanel.addToHistory(exprText);
			
			// Show abbreviated expression if too long
			String displayExpr = exprText.length() > 40 
					? exprText.substring(0, 37) + "..." 
					: exprText;
			buttonPanel.displayStatus(String.format("Rendered \"%s\" in %dms", displayExpr, duration));

		} catch (PicassoUserException e) {
			buttonPanel.displayError(e.getMessage());
		} catch (Exception e) {
			// Catch any unexpected errors
			buttonPanel.displayError("Unexpected error: " + e.getMessage());
		}
	}

	/**
	 * Converts from image space to domain space [-1, 1].
	 * 
	 * @param value  the pixel coordinate
	 * @param bounds the image dimension (width or height)
	 * @return the corresponding value in domain space
	 */
	protected double imageToDomainScale(int value, int bounds) {
		double range = DOMAIN_MAX - DOMAIN_MIN;
		return ((double) value / bounds) * range + DOMAIN_MIN;
	}

	/**
	 * Creates an expression tree from the user's input.
	 * 
	 * @return the root node of the expression tree, or null for empty expressions
	 * @throws PicassoUserException if the expression is invalid
	 */
	private ExpressionTreeNode createExpression() {
		String expressionText = buttonPanel.getExpressionText();

		if (expressionText.strip().isEmpty()) {
			buttonPanel.displayWarning("Enter an expression to evaluate");
			return null;
		}

		ExpressionTreeGenerator generator = new ExpressionTreeGenerator();
		return generator.makeExpression(expressionText);
	}
}
