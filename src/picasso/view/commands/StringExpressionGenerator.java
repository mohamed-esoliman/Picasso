package picasso.view.commands;

import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.view.ButtonPanel;

/**
 * Generates a random Picasso expression based on a provided text
 * 
 * The same input text will always produce the same expression
 * 
 * @author Mohamed Soliman
 */
public class StringExpressionGenerator implements Command<Pixmap> {

    private ButtonPanel buttonPanel;
    private Evaluator evaluator;

    private RandomExpressionGenerator generator;

    /**
     * Creates a new StringExpressionGenerator
     * 
     * @param buttonPanel the ButtonPanel where the generated expression will be
     *                    displayed
     * @param evaluator   the Evaluator to evaluate the expression
     */
    public StringExpressionGenerator(ButtonPanel buttonPanel, Evaluator evaluator) {
        this.buttonPanel = buttonPanel;
        this.evaluator = evaluator;
        this.generator = new RandomExpressionGenerator(buttonPanel, evaluator);
    }

    /**
     * Generates an expression from the provided text
     * 
     * @param target the Pixmap to render the expression on
     */
    @Override
    public void execute(Pixmap target) {
        String input = JOptionPane.showInputDialog(null, "Enter some text to generate an expression from:",
                "Text to Expression", JOptionPane.INFORMATION_MESSAGE);

        if (input.trim().isEmpty()) {
            buttonPanel.displayError("This cannot be empty");
            return;
        }

        int seed = input.trim().hashCode();
        String expression = generator.generateExpression(seed);

        buttonPanel.setExpressionText(expression);
        buttonPanel.displayStatus("Generated expression from: \"" + input.trim() + "\"");
        evaluator.execute(target);
    }
}