package picasso.parser;

import java.util.ArrayList;
import java.util.List;

/**
 * Version of ExpressionTreeGenerator that saves all steps the algo takes when converting infix to postfix.
 * Each time parent class calls onStep the message is store in a list in order to show later trough Learning Evaluator
 * @author Christian Hindsberg
 */

public class LearningExpressionTreeGenerator  extends ExpressionTreeGenerator {

    private final List<String> steps = new ArrayList<>();

    @Override
    protected void onStep(String message) {
        // Parse 
        String[] parts = message.split("\\|", 3);
        if (parts.length == 3) {
            String formatted = "Processing: " + parts[0] + "\n  Stack: " + parts[1] + "\n  Output: " + parts[2];
            steps.add(formatted);
        } else {
            steps.add(message);
        }
    }
    // returns all steps taken from conversions
    //@return list of formatted step strings
    public List<String> getSteps() {
        return steps;
    }
}

