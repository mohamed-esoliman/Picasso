package picasso.view;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

import picasso.model.Pixmap;

/**
 * Modern styled canvas for displaying the generated image.
 * 
 * @author Mohamed Soliman
 */
@SuppressWarnings("serial")
public class Canvas extends JPanel {

    private static final int CORNER_RADIUS = 8;
    
    /** keep track of the frame that contains this container */
    private JFrame myContainer;

    /** the pixel map of the displayed image */
    private Pixmap myPixmap;

    /**
     * Creates a canvas with no initial image.
     */
    public Canvas(JFrame container) {
        this(container, null);
    }

    /**
     * Creates a canvas with an image loaded from the given path.
     */
    public Canvas(JFrame container, String pixName) {
        setOpaque(false);
        setBackground(PicassoTheme.BG_MEDIUM);
        myContainer = container;
        myPixmap = new Pixmap(pixName);
        
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                myPixmap.setSize(getSize());
            }
        });
        
        refresh();
    }

    public Pixmap getPixmap() {
        return myPixmap;
    }

    public void refresh() {
        if (!myPixmap.getSize().equals(getSize())) {
            setSize(myPixmap.getSize());
            myContainer.setTitle("Picasso");
            myContainer.pack();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        
        // Create clipping shape for rounded corners
        Shape clip = new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 
                CORNER_RADIUS, CORNER_RADIUS);
        g2.setClip(clip);
        
        // Draw background
        g2.setColor(getBackground());
        g2.fillRect(0, 0, getWidth(), getHeight());
        
        // Draw the pixmap
        myPixmap.paint(g2);
        
        g2.dispose();
    }

    @Override
    public void setSize(Dimension size) {
        setPreferredSize(size);
        setMinimumSize(size);
        super.setSize(size);
    }
}
