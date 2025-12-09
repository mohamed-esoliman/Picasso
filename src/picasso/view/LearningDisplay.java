package picasso.view;

import java.awt.Component;
import java.awt.Font;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *Displays Infix to post fix conversion steps in a new scrollable window
 * @author Christian Hindsberg
 * 
 * @param expression original infix expression
 * @param steps list of formatted step strings
 * @param parent component  to which to center windows relative to
 * 
 */

//used this for as help to solve the issue with displaying long inputs and added on pur own functionality
//Source - https://stackoverflow.com/q
//Posted by Nyx, modified by community. See post 'Timeline' for change history
//Retrieved 2025-12-09, License - CC BY-SA 3.0

public class LearningDisplay {

	public static void show(String expression, List<String> steps, Component parent) {
		StringBuilder output = new StringBuilder();
		
		output.append("Original Expression: ").append(expression).append("\n\n");
		output.append("Converting from infix to postfix (left to right):\n");
		output.append("- Operands go directly to output\n");
		output.append("- Operators go to stack, then pop to output based on precedence\n\n");		
		
		for (String step : steps) {
			output.append(step).append("\n\n\n");
		}

		//FRAME
		JFrame frame = new JFrame("Learning Mode - " + expression);
		frame.setSize(700, 500);
		frame.setResizable(false);

		//TEXT AREA
		JTextArea textArea = new JTextArea(output.toString());
		textArea.setSize(650, 450);
		textArea.setLineWrap(false);
		textArea.setEditable(false);
		textArea.setVisible(true);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

		JScrollPane scroll = new JScrollPane(textArea);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

		frame.add(scroll);
		frame.setLocationRelativeTo(parent);
		frame.setVisible(true);
	}
}
