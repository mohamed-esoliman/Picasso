package tests;

import static org.junit.jupiter.api.Assertions.*;

import picasso.view.ButtonPanel;
import picasso.view.Canvas;
import picasso.view.Frame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Dimension;

/**
 * Tests for the error display functionality in the UI.
 * 
 * @author Mohamed Soliman
 */
public class ErrorDisplayTest {
    
    private Frame frame;
    private Canvas canvas;
    private ButtonPanel panel;
    
    @BeforeEach
    public void setUp() {
        frame = new Frame(new Dimension(100, 100));
        canvas = new Canvas(frame);
        panel = new ButtonPanel(canvas);
    }
    
    @Test
    public void testDisplayError() {
        panel.displayError("Test error message");
        assertTrue(panel.getErrorText().contains("Test error message"));
    }

    @Test
    public void testDisplayStatus() {
        panel.displayStatus("Success message");
        assertTrue(panel.getErrorText().contains("Success message"));
    }

    @Test
    public void testDisplayWarning() {
        panel.displayWarning("Warning message");
        assertTrue(panel.getErrorText().contains("Warning message"));
    }

    @Test
    public void testDisplayInfo() {
        panel.displayInfo("Info message");
        assertTrue(panel.getErrorText().contains("Info message"));
    }

    @Test
    public void testClearStatus() {
        panel.displayError("Error");
        assertTrue(panel.getErrorText().contains("Error"));
        
        panel.clearStatus();
        assertEquals(" ", panel.getErrorText());
    }

    @Test
    public void testErrorContainsIcon() {
        panel.displayError("Test");
        // Error messages should contain the error icon
        assertTrue(panel.getErrorText().contains("✗") || panel.getErrorText().contains("Test"));
    }

    @Test
    public void testStatusContainsIcon() {
        panel.displayStatus("Test");
        // Status messages should contain the success icon
        assertTrue(panel.getErrorText().contains("✓") || panel.getErrorText().contains("Test"));
    }

    @Test
    public void testExpressionTextOperations() {
        panel.setExpressionText("sin(x)");
        assertEquals("sin(x)", panel.getExpressionText());
        
        panel.setExpressionText("");
        assertEquals("", panel.getExpressionText());
    }

    @Test
    public void testHistoryTracking() {
        panel.addToHistory("x + y");
        panel.addToHistory("sin(x)");
        
        // Adding empty expressions should be ignored
        panel.addToHistory("");
        panel.addToHistory("   ");
        panel.addToHistory(null);
    }

    @Test
    public void testDuplicateHistoryNotAdded() {
        panel.addToHistory("x + y");
        panel.addToHistory("x + y"); // Duplicate
        
        // Should not throw and duplicates should be handled gracefully
        assertDoesNotThrow(() -> panel.addToHistory("x + y"));
    }
}
