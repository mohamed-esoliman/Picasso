package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.awt.Dimension;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.model.Pixmap;

/**
 * Tests for the Pixmap model class.
 * 
 * @author Mohamed Soliman
 */
class PixmapTests {

    private Pixmap pixmap;

    @BeforeEach
    void setUp() {
        pixmap = new Pixmap();
    }

    // Constructor Tests

    @Test
    void testDefaultConstructor() {
        Pixmap p = new Pixmap();
        
        assertEquals(Pixmap.DEFAULT_SIZE, p.getSize());
        assertEquals(Pixmap.DEFAULT_NAME, p.getName());
    }

    @Test
    void testDimensionConstructor() {
        Dimension size = new Dimension(100, 200);
        Pixmap p = new Pixmap(size);
        
        assertEquals(100, p.getSize().width);
        assertEquals(200, p.getSize().height);
    }

    @Test
    void testWidthHeightConstructor() {
        Pixmap p = new Pixmap(150, 250);
        
        assertEquals(150, p.getSize().width);
        assertEquals(250, p.getSize().height);
    }

    @Test
    void testWidthHeightColorConstructor() {
        Color testColor = Color.RED;
        Pixmap p = new Pixmap(50, 50, testColor);
        
        assertEquals(50, p.getSize().width);
        assertEquals(50, p.getSize().height);
        // Check that the color was set
        assertEquals(testColor, p.getColor(0, 0));
        assertEquals(testColor, p.getColor(25, 25));
    }

    @Test
    void testCopyConstructor() {
        pixmap.setColor(10, 10, Color.BLUE);
        
        Pixmap copy = new Pixmap(pixmap);
        
        assertEquals(pixmap.getSize(), copy.getSize());
        assertEquals(pixmap.getColor(10, 10), copy.getColor(10, 10));
    }

    // Bounds Checking Tests

    @Test
    void testIsInBoundsValid() {
        Pixmap p = new Pixmap(100, 100);
        
        assertTrue(p.isInBounds(0, 0));
        assertTrue(p.isInBounds(50, 50));
        assertTrue(p.isInBounds(99, 99));
    }

    @Test
    void testIsInBoundsInvalid() {
        Pixmap p = new Pixmap(100, 100);
        
        assertFalse(p.isInBounds(-1, 0));
        assertFalse(p.isInBounds(0, -1));
        assertFalse(p.isInBounds(100, 0));
        assertFalse(p.isInBounds(0, 100));
        assertFalse(p.isInBounds(150, 150));
    }

    // Color Get/Set Tests

    @Test
    void testSetAndGetColor() {
        Color testColor = new Color(128, 64, 192);
        
        pixmap.setColor(50, 50, testColor);
        Color retrieved = pixmap.getColor(50, 50);
        
        assertEquals(testColor.getRGB(), retrieved.getRGB());
    }

    @Test
    void testGetColorOutOfBounds() {
        // Out of bounds should return default color
        Color color = pixmap.getColor(-1, -1);
        assertEquals(Pixmap.DEFAULT_COLOR, color);
        
        color = pixmap.getColor(1000, 1000);
        assertEquals(Pixmap.DEFAULT_COLOR, color);
    }

    @Test
    void testSetColorOutOfBounds() {
        // Setting out of bounds should not throw, just ignore
        assertDoesNotThrow(() -> {
            pixmap.setColor(-1, -1, Color.RED);
            pixmap.setColor(1000, 1000, Color.BLUE);
        });
    }

    @Test
    void testMultipleColors() {
        pixmap.setColor(0, 0, Color.RED);
        pixmap.setColor(10, 10, Color.GREEN);
        pixmap.setColor(20, 20, Color.BLUE);
        
        assertEquals(Color.RED, pixmap.getColor(0, 0));
        assertEquals(Color.GREEN, pixmap.getColor(10, 10));
        assertEquals(Color.BLUE, pixmap.getColor(20, 20));
    }

    // Size Tests

    @Test
    void testGetSize() {
        Pixmap p = new Pixmap(123, 456);
        Dimension size = p.getSize();
        
        assertEquals(123, size.width);
        assertEquals(456, size.height);
    }

    @Test
    void testSetSizeWithDimension() {
        pixmap.setSize(new Dimension(200, 150));
        
        assertEquals(200, pixmap.getSize().width);
        assertEquals(150, pixmap.getSize().height);
    }

    @Test
    void testSetSizeWithWidthHeight() {
        pixmap.setSize(250, 175);
        
        assertEquals(250, pixmap.getSize().width);
        assertEquals(175, pixmap.getSize().height);
    }

    @Test
    void testSetSizeSmallerPreservesData() {
        // Set a color before resizing
        pixmap.setColor(10, 10, Color.MAGENTA);
        
        // Resize to smaller (but still includes point 10,10)
        pixmap.setSize(100, 100);
        
        // Original color should be preserved
        assertEquals(Color.MAGENTA, pixmap.getColor(10, 10));
    }

    @Test
    void testSetSizeLarger() {
        Pixmap p = new Pixmap(50, 50);
        p.setColor(25, 25, Color.CYAN);
        
        p.setSize(200, 200);
        
        assertEquals(200, p.getSize().width);
        assertEquals(200, p.getSize().height);
        // Original data should be preserved
        assertEquals(Color.CYAN, p.getColor(25, 25));
    }

    @Test
    void testSetSizeSameSize() {
        Dimension original = pixmap.getSize();
        pixmap.setColor(50, 50, Color.YELLOW);
        
        pixmap.setSize(original.width, original.height);
        
        // Should be unchanged
        assertEquals(original, pixmap.getSize());
        assertEquals(Color.YELLOW, pixmap.getColor(50, 50));
    }

    // Name Tests

    @Test
    void testGetNameDefault() {
        assertEquals(Pixmap.DEFAULT_NAME, pixmap.getName());
    }

    // Default Values Tests

    @Test
    void testDefaultSizeConstant() {
        assertEquals(300, Pixmap.DEFAULT_SIZE.width);
        assertEquals(300, Pixmap.DEFAULT_SIZE.height);
    }

    @Test
    void testDefaultColorConstant() {
        assertEquals(Color.BLACK, Pixmap.DEFAULT_COLOR);
    }

    @Test
    void testDefaultNameConstant() {
        assertEquals("Picasso", Pixmap.DEFAULT_NAME);
    }

    // Edge Cases

    @Test
    void testMinimumSize() {
        Pixmap p = new Pixmap(1, 1);
        
        assertEquals(1, p.getSize().width);
        assertEquals(1, p.getSize().height);
        assertTrue(p.isInBounds(0, 0));
        assertFalse(p.isInBounds(1, 0));
    }

    @Test
    void testCornerColors() {
        Pixmap p = new Pixmap(100, 100);
        
        // Set all four corners
        p.setColor(0, 0, Color.RED);       // Top-left
        p.setColor(99, 0, Color.GREEN);    // Top-right
        p.setColor(0, 99, Color.BLUE);     // Bottom-left
        p.setColor(99, 99, Color.YELLOW);  // Bottom-right
        
        assertEquals(Color.RED, p.getColor(0, 0));
        assertEquals(Color.GREEN, p.getColor(99, 0));
        assertEquals(Color.BLUE, p.getColor(0, 99));
        assertEquals(Color.YELLOW, p.getColor(99, 99));
    }

    @Test
    void testFillWithColor() {
        Pixmap p = new Pixmap(10, 10, Color.WHITE);
        
        // All pixels should be white
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                assertEquals(Color.WHITE, p.getColor(x, y));
            }
        }
    }
}

