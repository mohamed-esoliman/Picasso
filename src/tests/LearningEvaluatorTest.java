package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import picasso.parser.LearningExpressionTreeGenerator;

public class LearningEvaluatorTest {

    @Test
    public void testValidExpressionGeneratesSteps() {
        LearningExpressionTreeGenerator gen = new LearningExpressionTreeGenerator();
        gen.infixToPostfix("x + y");
        
        assertFalse(gen.getSteps().isEmpty());
    }

    @Test
    public void testComplexExpressionGeneratesSteps() {
        LearningExpressionTreeGenerator gen = new LearningExpressionTreeGenerator();
        gen.infixToPostfix("sin(x) + y * z");
        
        assertTrue(gen.getSteps().size() > 5);
    }

}