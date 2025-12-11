package picasso.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;

/**
 * Modern dark theme styling for Picasso.
 * Provides consistent colors, fonts, and component styling.
 * 
 * @author Mohamed Soliman
 */
public class PicassoTheme {
    
    // Color Palette - Sleek dark theme with accent colors
    public static final Color BG_DARK = new Color(24, 24, 27);           // Main background
    public static final Color BG_MEDIUM = new Color(39, 39, 42);         // Secondary background
    public static final Color BG_LIGHT = new Color(63, 63, 70);          // Tertiary/hover
    public static final Color BG_INPUT = new Color(30, 30, 35);          // Input field background
    
    public static final Color TEXT_PRIMARY = new Color(250, 250, 250);   // Primary text
    public static final Color TEXT_SECONDARY = new Color(161, 161, 170); // Secondary text
    public static final Color TEXT_MUTED = new Color(113, 113, 122);     // Muted text
    
    public static final Color ACCENT_PRIMARY = new Color(139, 92, 246);   // Purple accent
    public static final Color ACCENT_HOVER = new Color(167, 139, 250);    // Purple hover
    public static final Color ACCENT_SECONDARY = new Color(236, 72, 153); // Pink accent
    
    public static final Color SUCCESS = new Color(34, 197, 94);           // Green
    public static final Color ERROR = new Color(239, 68, 68);             // Red
    public static final Color WARNING = new Color(250, 204, 21);          // Yellow
    public static final Color INFO = new Color(59, 130, 246);             // Blue
    
    public static final Color BORDER = new Color(63, 63, 70);             // Border color
    
    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_INPUT = new Font("JetBrains Mono", Font.PLAIN, 14);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_STATUS = new Font("Segoe UI", Font.PLAIN, 12);
    
    // Dimensions
    public static final int PADDING = 16;
    public static final int PADDING_SMALL = 8;
    public static final int BORDER_RADIUS = 8;
    public static final int BUTTON_HEIGHT = 36;
    
    /**
     * Apply the dark theme to the entire application.
     */
    public static void applyTheme() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Use default look and feel
        }
        
        // Global UI defaults
        UIManager.put("Panel.background", BG_DARK);
        UIManager.put("Label.foreground", TEXT_PRIMARY);
        UIManager.put("TextField.background", BG_INPUT);
        UIManager.put("TextField.foreground", TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground", TEXT_PRIMARY);
        UIManager.put("Button.background", BG_MEDIUM);
        UIManager.put("Button.foreground", TEXT_PRIMARY);
    }
    
    /**
     * Creates a styled panel with the default dark background.
     */
    public static JPanel createPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_DARK);
        return panel;
    }
    
    /**
     * Creates a styled label with the primary text color.
     */
    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT_PRIMARY);
        label.setFont(FONT_LABEL);
        return label;
    }
    
    /**
     * Creates a styled text field with dark theme.
     */
    public static JTextField createTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(TEXT_PRIMARY);
        field.setFont(FONT_INPUT);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(BORDER_RADIUS, BORDER),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 40));
        return field;
    }
    
    /**
     * Creates a styled primary button (accent colored).
     */
    public static JButton createPrimaryButton(String text) {
        JButton button = createButton(text);
        styleAsPrimary(button);
        return button;
    }
    
    /**
     * Creates a styled secondary button (subtle).
     */
    public static JButton createSecondaryButton(String text) {
        JButton button = createButton(text);
        styleAsSecondary(button);
        return button;
    }
    
    private static JButton createButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(getBackground().darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(getBackground().brighter());
                } else {
                    g2.setColor(getBackground());
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), BORDER_RADIUS, BORDER_RADIUS);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setUI(new BasicButtonUI());
        button.setFont(FONT_BUTTON);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(button.getPreferredSize().width + 24, BUTTON_HEIGHT));
        
        return button;
    }
    
    private static void styleAsPrimary(JButton button) {
        button.setBackground(ACCENT_PRIMARY);
        button.setForeground(TEXT_PRIMARY);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(ACCENT_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(ACCENT_PRIMARY);
            }
        });
    }
    
    private static void styleAsSecondary(JButton button) {
        button.setBackground(BG_MEDIUM);
        button.setForeground(TEXT_PRIMARY);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(BG_LIGHT);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(BG_MEDIUM);
            }
        });
    }
    
    /**
     * Creates a styled status bar.
     */
    public static JPanel createStatusBar(JLabel statusLabel) {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(BG_MEDIUM);
        statusBar.setBorder(BorderFactory.createEmptyBorder(10, PADDING, 10, PADDING));
        
        statusLabel.setFont(FONT_STATUS);
        statusLabel.setForeground(TEXT_SECONDARY);
        statusBar.add(statusLabel, BorderLayout.CENTER);
        
        return statusBar;
    }
    
    /**
     * Creates a header panel with title and subtitle.
     */
    public static JPanel createHeader(String title, String subtitle) {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(PADDING, PADDING, PADDING_SMALL, PADDING));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(FONT_SUBTITLE);
        subtitleLabel.setForeground(TEXT_MUTED);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        header.add(titleLabel);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitleLabel);
        
        return header;
    }
    
    /**
     * Custom rounded border.
     */
    public static class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;
        
        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
        }
        
        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.right = insets.top = insets.bottom = radius / 2;
            return insets;
        }
    }
}

