package picasso.view.commands;

import java.util.List;

import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.parser.LearningExpressionTreeGenerator;
import picasso.parser.PicassoUserException;
import picasso.util.Command;
import picasso.view.ButtonPanel;

/**
 * Learning mode version of expression evaluation 
 * Instead of showing a pircute it shows every step take going from infix to postfix in a pop up window the user can click trough 
 * @author Christian Hindsberg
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

            List<String> steps = gen.getSteps();   

            for (String step :steps) {
                JOptionPane.showMessageDialog(
                		buttonPanel,
                		step,
                		"Learning Mode",
                        JOptionPane.INFORMATION_MESSAGE
                   
                );
            }

        } catch (PicassoUserException e) {
            buttonPanel.displayError(e.getMessage());
        }
    }
}
