
package picasso.view.commands;

import java.awt.Color;
import picasso.view.commands.Evaluator;
import java.awt.Dimension;
import java.awt.Frame;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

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
	
	/** The Evaluator object that the program will use to evaluate the expression read from the file. */ 
	private Evaluator evaluator;
	
	/**
	 * Constructs a new FileReader object that can read text from a file into a ButtonPanel object
	 * 
	 * @param bp the ButtonPanel object into which the text will be read.
	 */
	public FileReader(ButtonPanel bp, Evaluator e) {
		super(JFileChooser.OPEN_DIALOG);
		buttonPanel = bp;
		evaluator = e;
	}
	
	/**
	 * Prompts the user for a file to read from and then inputs the expression from that file into the
	 * ButtonPanel object and evaluates it.
	 * 
	 * @param target the Pixmap to modify based on the expression read from the file.
	 */
	@Override
	public void execute(Pixmap target) {
		String file = getFileName();
		
		//Error handling for if the user presses cancel.
		if (file == null) {
			return;  
		}
		
		try {
			List<String> expressions = Files.readAllLines(Paths.get(file));
			for (String expression : expressions) {
				
				// If the expression is empty line, just skip it
				if (expression.strip().length() == 0) {
					continue;
				}				

				buttonPanel.setExpressionText(expression);
				evaluator.execute(target);
			}
		}
			
		 catch (IOException e) {
			 picasso.view.Frame.getButtonPanel().displayError("File not valid expression");
		}
	}
}
	
