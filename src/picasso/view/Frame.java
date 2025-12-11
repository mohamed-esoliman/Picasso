package picasso.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

import picasso.model.Pixmap;
import picasso.util.ThreadedCommand;
import picasso.view.commands.*;

/**
 * Main container for the Picasso application with modern dark theme.
 *
 * @author Mohamed Soliman
 */
@SuppressWarnings("serial")
public class Frame extends JFrame {

    private static ButtonPanel commands;
    private static Canvas canvas;

    /**
     * Getter for the button panel.
     */
    public static ButtonPanel getButtonPanel() {
        return commands;
    }

    /**
     * Getter for the canvas.
     */
    public static Canvas getCanvas() {
        return canvas;
    }

    public Frame(Dimension size) {
        // Apply theme before creating components
        PicassoTheme.applyTheme();
        
        setTitle("Picasso");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(PicassoTheme.BG_DARK);
        
        // Main layout
        setLayout(new BorderLayout());

        // Create canvas with modern styling
        canvas = new Canvas(this);
        canvas.setSize(size);
        canvas.addMouseListener(new CanvasMouseListener());
        
        // Canvas wrapper with padding and shadow effect
        JPanel canvasWrapper = new JPanel(new BorderLayout());
        canvasWrapper.setBackground(PicassoTheme.BG_DARK);
        canvasWrapper.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, PicassoTheme.PADDING, PicassoTheme.PADDING, PicassoTheme.PADDING),
            new ShadowBorder()
        ));
        canvasWrapper.add(canvas, BorderLayout.CENTER);

        // Create control panel
        commands = new ButtonPanel(canvas);
        Evaluator evaluator = new Evaluator(commands);

        // Add commands with emojis for better visual appeal
        commands.add("🎲 Random", new RandomExpressionCommand(commands, evaluator));
        commands.add("✏ Text", new StringExpressionCommand(commands, evaluator));
        commands.add("📂 Open", new Reader());
        commands.add("📄 Read", new FileReader(commands, evaluator));
        commands.add("Evaluate", new ThreadedCommand<Pixmap>(canvas, evaluator));
        commands.add("💾 Save", new Writer());
        commands.add("📚 Learn", new LearningEvaluator(commands));

        // Assemble the UI
        add(commands, BorderLayout.NORTH);
        add(canvasWrapper, BorderLayout.CENTER);
        add(commands.getStatusBar(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // Center on screen
        
        // Set minimum size
        setMinimumSize(new Dimension(600, 500));
    }
    
    /**
     * Custom shadow border for the canvas.
     */
    private static class ShadowBorder extends AbstractBorder {
        private static final int SHADOW_SIZE = 4;
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Draw shadow layers
            for (int i = 0; i < SHADOW_SIZE; i++) {
                int alpha = 20 - (i * 4);
                g2.setColor(new Color(0, 0, 0, Math.max(alpha, 0)));
                g2.drawRoundRect(x + i, y + i, width - 1 - (i * 2), height - 1 - (i * 2), 8, 8);
            }
            
            // Draw border
            g2.setColor(PicassoTheme.BORDER);
            g2.drawRoundRect(x + SHADOW_SIZE - 1, y + SHADOW_SIZE - 1, 
                    width - (SHADOW_SIZE * 2) + 1, height - (SHADOW_SIZE * 2) + 1, 6, 6);
            
            g2.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(SHADOW_SIZE, SHADOW_SIZE, SHADOW_SIZE, SHADOW_SIZE);
        }
    }
}
