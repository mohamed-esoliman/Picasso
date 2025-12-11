package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ErrorType;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.PicassoUserException;
import picasso.parser.Tokenizer;

/**
 * Tests for the error handling and notification system.
 * Tests that errors are properly categorized and have helpful messages.
 * 
 * @author Mohamed Soliman
 */
class ErrorHandlingTests {

    private ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;

    @BeforeEach
    void setUp() {
        parser = new ExpressionTreeGenerator();
        tokenizer = new Tokenizer();
    }

    // ErrorType Tests
    
    @Test
    void testErrorTypeDisplayNames() {
        assertEquals("Syntax Error", ErrorType.SYNTAX.getDisplayName());
        assertEquals("Semantic Error", ErrorType.SEMANTIC.getDisplayName());
        assertEquals("File Error", ErrorType.FILE.getDisplayName());
        assertEquals("Argument Error", ErrorType.ARGUMENT.getDisplayName());
        assertEquals("Color Error", ErrorType.COLOR.getDisplayName());
        assertEquals("Image Error", ErrorType.IMAGE.getDisplayName());
        assertEquals("Error", ErrorType.GENERAL.getDisplayName());
    }

    // PicassoUserException Tests

    @Test
    void testBasicExceptionCreation() {
        PicassoUserException e = new PicassoUserException("Test message");
        
        assertNotNull(e.getMessage());
        assertTrue(e.getMessage().contains("Test message"));
        assertEquals(ErrorType.GENERAL, e.getErrorType());
        assertNull(e.getSuggestion());
    }

    @Test
    void testTypedExceptionCreation() {
        PicassoUserException e = new PicassoUserException(ErrorType.SYNTAX, "Missing parenthesis");
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
        assertTrue(e.getMessage().contains("Syntax Error"));
        assertTrue(e.getMessage().contains("Missing parenthesis"));
    }

    @Test
    void testExceptionWithSuggestion() {
        PicassoUserException e = new PicassoUserException(
                ErrorType.SEMANTIC, 
                "Undefined variable: foo",
                "Define it first using: foo = <expression>");
        
        assertEquals(ErrorType.SEMANTIC, e.getErrorType());
        assertEquals("Define it first using: foo = <expression>", e.getSuggestion());
        assertTrue(e.getMessage().contains("→")); // Arrow separates error from suggestion
    }

    // Syntax Error Tests

    @Test
    void testMissingOpeningParenthesisError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("x + y)");
        });
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
        assertTrue(e.getMessage().toLowerCase().contains("parenthesis") || 
                   e.getMessage().toLowerCase().contains("("));
    }

    @Test
    void testMissingClosingParenthesisError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("(x + y");
        });
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
    }

    @Test
    void testUnrecognizedTokenError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("?");
        });
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
        assertTrue(e.getMessage().toLowerCase().contains("unrecognized"));
    }

    @Test
    void testExtraOperandsError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("x y");
        });
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
    }

    // Semantic Error Tests

    @Test
    void testUndefinedVariableError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("undefined_var");
        });
        
        assertEquals(ErrorType.SEMANTIC, e.getErrorType());
        assertTrue(e.getMessage().toLowerCase().contains("undefined") || 
                   e.getMessage().toLowerCase().contains("does not exist"));
    }

    // Color Error Tests

    @Test
    void testColorOutOfRangeError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            tokenizer.parseTokens("[2, 0, 0]"); // Red > 1
        });
        
        assertEquals(ErrorType.COLOR, e.getErrorType());
        assertTrue(e.getMessage().toLowerCase().contains("range") || 
                   e.getMessage().toLowerCase().contains("red"));
    }

    @Test
    void testColorMissingComponentError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            tokenizer.parseTokens("[1, 1]"); // Missing blue
        });
        
        assertEquals(ErrorType.COLOR, e.getErrorType());
    }

    @Test
    void testColorInvalidFormatError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            tokenizer.parseTokens("[a, b, c]"); // Not numbers
        });
        
        assertEquals(ErrorType.COLOR, e.getErrorType());
    }

    // Argument Error Tests

    @Test
    void testMissingFunctionArgumentError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("sin()");
        });
        
        assertEquals(ErrorType.ARGUMENT, e.getErrorType());
    }

    @Test
    void testMissingOperatorArgumentError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("x +");
        });
        
        assertEquals(ErrorType.ARGUMENT, e.getErrorType());
    }

    // Image Error Tests

    @Test
    void testImageNotFoundError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("\"nonexistent_image_12345.jpg\"");
        });
        
        assertEquals(ErrorType.IMAGE, e.getErrorType());
        assertTrue(e.getMessage().toLowerCase().contains("not found") || 
                   e.getMessage().toLowerCase().contains("image"));
    }

    // Edge Cases

    @Test
    void testEmptyExpressionHandling() {
        // Empty expression should not crash - may return null or throw
        try {
            parser.makeExpression("");
            // If it doesn't throw, it should return null
        } catch (Exception e) {
            // Any exception is acceptable for empty input
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void testWhitespaceOnlyExpression() {
        try {
            parser.makeExpression("   \t\n  ");
        } catch (Exception e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void testMismatchedCommaError() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("x, y");
        });
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
    }

    @Test
    void testNestedParenthesesMismatch() {
        PicassoUserException e = assertThrows(PicassoUserException.class, () -> {
            parser.makeExpression("((x + y)");
        });
        
        assertEquals(ErrorType.SYNTAX, e.getErrorType());
    }

    // Error Message Quality Tests

    @Test
    void testErrorMessagesAreDescriptive() {
        // All errors should have meaningful, non-empty messages
        try {
            parser.makeExpression(")");
        } catch (PicassoUserException e) {
            assertNotNull(e.getMessage());
            assertFalse(e.getMessage().isEmpty());
            assertTrue(e.getMessage().length() > 10, 
                    "Error messages should be descriptive, not too short");
        }
    }

    @Test
    void testErrorSuggestionsAreHelpful() {
        try {
            parser.makeExpression("unknown_variable_xyz");
        } catch (PicassoUserException e) {
            if (e.getSuggestion() != null) {
                assertFalse(e.getSuggestion().isEmpty());
                // Suggestion should help fix the problem
                assertTrue(e.getSuggestion().toLowerCase().contains("define") ||
                           e.getSuggestion().toLowerCase().contains("="));
            }
        }
    }
}

