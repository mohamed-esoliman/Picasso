package picasso.parser;

import java.util.ArrayList;
import java.util.List;

/**
 * Extended ExpressionTreeGenerator that records all conversion steps.
 * Saves step-by-step information for the learning mode display.
 * 
 * @author Mohamed Soliman
 */
public class LearningExpressionTreeGenerator extends ExpressionTreeGenerator {

    private final List<String> steps = new ArrayList<>();

    /**
     * Parses a step in the program so that we display it appropriately in the learning window
     * @param message the message from a step to parse
     */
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
    
    /**
     * Returns all steps taken from conversions
     * @return list of formatted step strings
     */
    public List<String> getSteps() {
        return steps;
    }
}

