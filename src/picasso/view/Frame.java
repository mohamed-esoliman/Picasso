package picasso.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;

import picasso.model.Pixmap;
import picasso.util.ThreadedCommand;
import picasso.view.commands.*;

import javax.swing.JLabel;

/**
 * Main container for the Picasso application
 *
 * @author Robert Duvall (rcd@cs.duke.edu)
 * @author Christian Hindsberg
 * @author Kriya Shah
 * @author Mohamed Soliman
 */
@SuppressWarnings("serial")
public class Frame extends JFrame {

	private static ButtonPanel commands;
	private static Canvas canvas;

	/*
	 * Getter for the button panel
	 */
	public static ButtonPanel getButtonPanel() {
		return commands;
	}

	/*
	 * Getter for the canvas
	 */
	public static Canvas getCanvas() {
		return canvas;
	}

	public Frame(Dimension size) {
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		// create GUI components
		canvas = new Canvas(this);
		canvas.setSize(size);

		// listener for the mouse hover debug feature
		canvas.addMouseListener(new CanvasMouseListener());

		// add commands to test here
		commands = new ButtonPanel(canvas);
		Evaluator evaluator = new Evaluator(commands);

		commands.add("Random Expression", new RandomExpressionGenerator(commands, evaluator));
		commands.add("Random Expression From Text", new StringExpressionGenerator(commands, evaluator));
		commands.add("Open", new Reader());
		commands.add("Read", new FileReader(commands, evaluator));
		commands.add("Evaluate", new ThreadedCommand<Pixmap>(canvas, evaluator));
		commands.add("Save", new Writer());
		commands.add("Learning", new LearningEvaluator(commands));

		// Error handling
		JLabel statusLabel = commands.getStatusLabel();
		statusLabel.setPreferredSize(new Dimension(400, 20));

		getContentPane().add(canvas, BorderLayout.CENTER);
		getContentPane().add(commands, BorderLayout.NORTH);
		getContentPane().add(statusLabel, BorderLayout.SOUTH);// makes errors appear at bottom

		pack();
	}
}