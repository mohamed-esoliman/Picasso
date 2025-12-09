package picasso.parser;

import java.util.ArrayList;
import java.util.List;

/**
 * Version of ExpressionTreeGenerator that saves all steps the algo take when converting infix to postfix.
 * Each time parent class calls onStep the message is store in a list in order to show later trough Learning Evaluator
 * @author Christian Hindsberg
 */

public class LearningExpressionTreeGenerator  extends ExpressionTreeGenerator {

    private final List<String> steps = new ArrayList<>();

    @Override
    protected void onStep(String message) {
        steps.add(message);
    }

    public List<String> getSteps() {
        return steps;
    }
}

