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

        assertFalse(steps.isEmpty(), "should produce steps for functions");
    }



    @Test
    public void testNewGeneratorStartsEmpty() {
        List<String> steps = generator.getSteps();
        assertTrue(steps.isEmpty(), "new generator should be emptu");
    }

    @Test
    public void testStepsAccumulateAcrossMultipleCalls() {
        generator.infixToPostfix("x");
        int firstSize = generator.getSteps().size();

        generator.infixToPostfix("y");
        int secondSize = generator.getSteps().size();

        assertTrue(secondSize > firstSize, "steps should increase over calls");
    }

    @Test
    public void testComplexExpressionProducesMultipleSteps() {
        generator.infixToPostfix("x + y * z");
        List<String> steps = generator.getSteps();
        assertTrue(steps.size() >= 5, "expression should make many steps");
    }
}