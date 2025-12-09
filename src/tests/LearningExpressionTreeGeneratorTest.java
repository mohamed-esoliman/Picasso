package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List; 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.LearningExpressionTreeGenerator;

//only it should do is record steps of ExpressionTreeGeneraot torugh onStep() 
//ExpressionTreeGenerator is tested elswhere

public class LearningExpressionTreeGeneratorTest {

    private LearningExpressionTreeGenerator generator;

    @BeforeEach
    public void setUp() {
        generator = new LearningExpressionTreeGenerator();
    }

    @Test
    public void testSimpleExpressionProducesSteps() {
        generator.infixToPostfix("x + y");
        List<String> steps = generator.getSteps();

        assertFalse(steps.isEmpty(), "should record");
    }

    @Test
    public void testFunctionExpressionProducesSteps() {
        generator.infixToPostfix("sin(x)");
        List<String> steps = generator.getSteps();

        assertFalse(steps.isEmpty(), "should produce on step");
    }

    @Test
    public void testStepsAreUpdatedOnSecondCall() {
        generator.infixToPostfix("x + y");
        int firstSize = generator.getSteps().size();

        generator.infixToPostfix("x * y");
        int secondSize = generator.getSteps().size();

        assertFalse(generator.getSteps().isEmpty());
        assertTrue(secondSize >= firstSize, "should still have steps");
    }
}
