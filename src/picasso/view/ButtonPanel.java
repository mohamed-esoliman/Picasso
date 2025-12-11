package picasso.view;

import javax.swing.BoxLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Point;

import javax.swing.JPanel;
import javax.swing.JButton;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.util.NamedCommand;
import java.util.ArrayList;
import java.util.List;

/**
 * The collection of commands represented as buttons that apply to the active
 * image.
 * 
 * @author Robert C Duvall
 * @author Kriya Shah
 * @author Christian Hindsberg
 * @author Brenda Iradukunda
 */
@SuppressWarnings("serial")
public class ButtonPanel extends JPanel {
	private JButton evaluateButton; // to make enter work
	private Canvas myView;
	private JTextField expressionField; // for input
	private JPanel buttonRow; // buttons row
	private JLabel statusLabel = new JLabel(" "); // error displaying

	private List<String> history = new ArrayList<>();
	private int historyIndex = -1;

	/**
	 * Create panel that will update the given picasso.view.
	 * 
	 * @param view the Canvas that the panel's buttons update
	 */
	public ButtonPanel(Canvas view) {
		myView = view;

		// two rows
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		// Expression input
		JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
		expressionField = new JTextField(50);
		inputRow.add(new JLabel("Expression:"));
		inputRow.add(expressionField);
		add(inputRow);

		// Buttons
		buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
		add(buttonRow);

		// Enter key evaluates
		expressionField.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (evaluateButton != null) {
					evaluateButton.doClick();
				}
			}
		});

		// For the error message to not be permanent + history navigation
		expressionField.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyTyped(java.awt.event.KeyEvent e) {
				statusLabel.setText(" ");
			}

			@Override
			public void keyPressed(java.awt.event.KeyEvent e) {
				int code = e.getKeyCode();

				if (code == java.awt.event.KeyEvent.VK_UP) {
					// Move backward in history
					if (historyIndex > 0) {
						historyIndex--;
						expressionField.setText(history.get(historyIndex));
					}
				} else if (code == java.awt.event.KeyEvent.VK_DOWN) {
					// Move forward in history
					if (historyIndex < history.size() - 1) {
						historyIndex++;
						expressionField.setText(history.get(historyIndex));
					} else {
						// Past newest entry → clear field
						historyIndex = history.size();
						expressionField.setText("");
					}
				}
			}
		});
	}

	/**
	 * Saves an evaluation after evaluate succeeds
	 * 
	 * @param expr the expression to add
	 */
	public void addToHistory(String expr) {
		if (expr != null && !expr.trim().isEmpty()) {
			if (history.isEmpty() || !history.get(history.size() - 1).equals(expr)) {
				history.add(expr);
			}
			historyIndex = history.size();
		}
	}

	/**
	 * Getter for testing the status label Jlabel object 
	 */
	public JLabel getStatusLabel() {
		return statusLabel;
	}

	/**
	 * Getter for testing the status label text
	 */
	public String getErrorText() {
		return statusLabel.getText();
	}

	/**
	 * Getter for the text input of the expression field
	 */
	public String getExpressionText() {
		return expressionField.getText();
	}

	/**
	 * Sets the text in the input.
	 * 
	 * @param text the text to enter into the input field.
	 */
	public void setExpressionText(String text) {
		expressionField.setText(text);
	}

	/**
	 * Add the given Command as a button with the given button text. When the button
	 * is clicked, the command is executed and the associated canvas is updated.
	 * 
	 * @param buttonText the text for the button
	 * @param action     the action associated with the new button
	 */
	public void add(String buttonText, final Command<Pixmap> action) {
		JButton button = new JButton(buttonText);
		if (buttonText.equalsIgnoreCase("Evaluate")) {
			evaluateButton = button;
		}

		button.addActionListener(e -> {
			action.execute(myView.getPixmap());
			myView.refresh();
		});

		// now I make it add the button to the button row
		buttonRow.add(button);
	}

	/**
	 * Add the given Command as a button. The button's text will be the given
	 * command's name.
	 * 
	 * @param action the command associated with the new button
	 */
	public void add(NamedCommand<Pixmap> action) {
		add(action.getName(), action);
	}

	// Error-for evaluator
	public void displayError(String msg) {
		statusLabel.setForeground(Color.RED);
		statusLabel.setText(" " + msg);
	}

	/*
	 * Status info for non-errors Used to let user know if they successfully assign
	 * a variable
	 * 
	 * @param msg the string that we display to the user
	 */
	public void displayStatus(String msg) {
		statusLabel.setForeground(Color.GREEN.darker());
		statusLabel.setText(" " + msg);
	}

	/*
	 * Sets a new DEBUG information. When user clicks on the canvas, they see the x
	 * and y values with their corresponding RGB colors
	 * 
	 * @param clickPoint the point that the user clicked on the canvas
	 * 
	 * @param pixMap the object that has the picture where we get the color values
	 * from
	 */
	public void displayDebug(Point clickPoint, Pixmap pixmap) {
		Color pointColor = pixmap.getColor(clickPoint.x, clickPoint.y);

		// We need to scale the clickPoint x and y values to be from [-1, 1]
		double scaledPointX = ((2.0 * clickPoint.x) / pixmap.getSize().width) - 1;
		double scaledPointY = ((2.0 * clickPoint.y) / pixmap.getSize().height) - 1;

		// Scale RGB values
		double r = pointColor.getRed() / 127.5 - 1;
		double g = pointColor.getGreen() / 127.5 - 1;
		double b = pointColor.getBlue() / 127.5 - 1;

		// Using string builder just to make it easy to read but it can just be one long
		// string aswell
		StringBuilder msg = new StringBuilder();
		msg.append("Location: X=" + String.format("%.2f", scaledPointX));
		msg.append(", Y=" + String.format("%.2f", scaledPointY));
		msg.append(". Color: Red=" + String.format("%.2f", r));
		msg.append(", Green=" + String.format("%.2f", g));
		msg.append(", Blue=" + String.format("%.2f", b));

		// Only do the debug if it is actually within the canvas
		if (!(scaledPointX < -1 || scaledPointX > 1 || scaledPointY < -1 || scaledPointY > 1)) {
			statusLabel.setForeground(Color.MAGENTA.darker());
			statusLabel.setText(" " + msg.toString());
		}
	}

}
