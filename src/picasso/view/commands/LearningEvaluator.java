package picasso.view.commands;


import picasso.model.Pixmap;
import picasso.parser.LearningExpressionTreeGenerator;
import picasso.parser.PicassoUserException;
import picasso.util.Command;
import picasso.view.ButtonPanel;
import picasso.view.LearningDisplay;

/**
 * Command to display learning mode showing infix to postfix conversion.
 * 
 * @author Mohamed Soliman
 */
public class LearningEvaluator implements Command<Pixmap> {

    private final ButtonPanel buttonPanel;

    public LearningEvaluator(ButtonPanel buttonPanel) {
        this.buttonPanel = buttonPanel;
    }

    @Override
    public void execute(Pixmap target) {
        try {
            String infix = buttonPanel.getExpressionText();

            LearningExpressionTreeGenerator gen = new LearningExpressionTreeGenerator();
            gen.infixToPostfix(infix);

            LearningDisplay.show(infix, gen.getSteps(), buttonPanel);

        } catch (PicassoUserException e) {
            buttonPanel.displayError(e.getMessage());
        }
    }
}
