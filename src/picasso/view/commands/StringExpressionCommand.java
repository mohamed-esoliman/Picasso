package picasso.view.commands;

import javax.swing.JOptionPane;

import picasso.generator.StringExpressionGenerator;
import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.view.ButtonPanel;

/**
 * Command that generates a Picasso expression from user-provided text
 * 
 * The same input text will always produce the same expression
 * 
 * @author Mohamed Soliman
 */
public class StringExpressionCommand implements Command<Pixmap> {

    private ButtonPanel buttonPanel;
    private Evaluator evaluator;
    private StringExpressionGenerator generator;

    /**
     * Creates a new StringExpressionCommand
     * 
     * @param buttonPanel the ButtonPanel to display the expression
     * @param evaluator   the Evaluator to evaluate the expression
     */
    public StringExpressionCommand(ButtonPanel buttonPanel, Evaluator evaluator) {
        this.buttonPanel = buttonPanel;
        this.evaluator = evaluator;
        this.generator = new StringExpressionGenerator();
    }

    /**
     * Prompts user for text, generates expression, displays it, and evaluates it
     * 
     * @param target the Pixmap to render the expression onto
     */
    @Override
    public void execute(Pixmap target) {
        String input = JOptionPane.showInputDialog(
                null,
                "Enter some text to generate an expression from:",
                "Text to Expression",
                JOptionPane.INFORMATION_MESSAGE);

        // User cancelled
        if (input == null) {
            return;
        }

        if (input.trim().isEmpty()) {
            buttonPanel.displayError("Text cannot be empty");
            return;
        }

        String expression = generator.generate(input);
        buttonPanel.setExpressionText(expression);
        buttonPanel.displayStatus("Generated expression from: \"" + input.trim() + "\"");
        evaluator.execute(target);
    }
}
