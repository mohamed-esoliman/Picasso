package picasso.view.commands;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.util.List;

import javax.swing.JFileChooser;

import picasso.model.Pixmap;
import picasso.parser.PicassoUserException;
import picasso.util.FileCommand;
import picasso.view.ButtonPanel;

/**
 * Reads expressions directly from a file and evaluates them.
 * 
 * @author Mohamed Soliman
 */
public class FileReader extends FileCommand<Pixmap> {

	private ButtonPanel buttonPanel;
	private Evaluator evaluator;

	/**
	 * Constructs a new FileReader that reads expressions from files.
	 * 
	 * @param buttonPanel the ButtonPanel to display expressions
	 * @param evaluator   the Evaluator to evaluate expressions
	 */
	public FileReader(ButtonPanel buttonPanel, Evaluator evaluator) {
		super(JFileChooser.OPEN_DIALOG);
		this.buttonPanel = buttonPanel;
		this.evaluator = evaluator;
	}

	/**
	 * Prompts the user for a file and evaluates each expression in it.
	 * 
	 * @param target the Pixmap to render the expressions onto
	 */
	@Override
	public void execute(Pixmap target) {
		String file = getFileName();

		if (file == null) {
			return;
		}

		try {
			List<String> expressions = Files.readAllLines(Paths.get(file));
			
			if (expressions.isEmpty()) {
				buttonPanel.displayWarning("File is empty: " + getBaseName(file));
				return;
			}

			int lineNum = 0;
			int successCount = 0;
			
			for (String expression : expressions) {
				lineNum++;
				if (expression.strip().isEmpty() || expression.strip().startsWith("//")) {
					continue; // Skip empty lines and comments
				}
				
				try {
					buttonPanel.setExpressionText(expression);
					evaluator.execute(target);
					successCount++;
				} catch (PicassoUserException e) {
					buttonPanel.displayError("Line " + lineNum + ": " + e.getMessage());
					return; // Stop on first error
				}
			}
			
			if (successCount > 0) {
				buttonPanel.displayStatus("Evaluated " + successCount + " expression(s) from " + getBaseName(file));
			}
			
		} catch (NoSuchFileException e) {
			buttonPanel.displayError("File not found: " + getBaseName(file));
		} catch (IOException e) {
			buttonPanel.displayError("Could not read file: " + e.getMessage());
		}
	}
	
	/**
	 * Extracts the base filename from a path.
	 */
	private String getBaseName(String path) {
		int lastSlash = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
		return lastSlash >= 0 ? path.substring(lastSlash + 1) : path;
	}
}
