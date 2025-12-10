package picasso.view.commands;

import picasso.generator.RandomExpressionGenerator;
import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.view.ButtonPanel;

/**
 * Command that generates a random Picasso expression and evaluates it
 * 
 * @author Kriya Shah
 * @author Mohamed Soliman
 */
public class RandomExpressionCommand implements Command<Pixmap> {

    private ButtonPanel buttonPanel;
    private Evaluator evaluator;
    private RandomExpressionGenerator generator;

    /**
     * Creates a new RandomExpressionCommand
     * 
     * @param buttonPanel the ButtonPanel to display the expression
     * @param evaluator   the Evaluator to evaluate the expression
     */
    public RandomExpressionCommand(ButtonPanel buttonPanel, Evaluator evaluator) {
        this.buttonPanel = buttonPanel;
        this.evaluator = evaluator;
        this.generator = new RandomExpressionGenerator();
    }

    /**
     * Generates a random expression, displays it, and evaluates it
     * 
     * @param target the Pixmap to render the expression onto
     */
    @Override
    public void execute(Pixmap target) {
        String expression = generator.generate();
        buttonPanel.setExpressionText(expression);
        evaluator.execute(target);
    }
}
