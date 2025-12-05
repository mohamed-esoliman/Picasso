package tests;

import static org.junit.jupiter.api.Assertions.*;


import picasso.view.ButtonPanel;
import picasso.view.Canvas;
import picasso.view.Frame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Dimension;

public class ErrorDisplayTest{
	
    private Frame frame;
    private Canvas canvas;
    private ButtonPanel panel;
    
    @BeforeEach
    public void setUp() {
        frame = new Frame(new Dimension(100, 100));
        canvas = new Canvas(frame);
        panel  = new ButtonPanel(canvas);
    }
    
@Test
public void testDisplayError() {	
	panel.displayError("Test error message");
	assertEquals(" Test error message", panel.getErrorText());
}

@Test
public void testClearError() {
	panel.displayError("Error");
	assertEquals(" Error", panel.getErrorText());
	
	panel.displayError(" ");
	assertEquals("  ", panel.getErrorText());
}

@Test
public void testParseErrorMessage() {
	// Test actual parser error messages
	panel.displayError("User Exception: Mismatched Parentheses");
	assertEquals(" User Exception: Mismatched Parentheses", panel.getErrorText());
}

@Test
public void testEmptyErrorMessage() {	
	panel.displayError("");
	assertEquals(" ", panel.getErrorText());
}

@Test
public void testNullErrorMessage() {	
	panel.displayError(null);
	assertEquals(" null", panel.getErrorText());
}

}
