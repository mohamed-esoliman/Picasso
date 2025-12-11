package picasso.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import picasso.model.Pixmap;
import picasso.parser.ErrorType;
import picasso.util.Command;
import picasso.util.NamedCommand;
import java.util.ArrayList;
import java.util.List;

/**
 * Modern styled control panel with expression input and action buttons.
 * 
 * @author Mohamed Soliman
 */
@SuppressWarnings("serial")
public class ButtonPanel extends JPanel {
    
    // Auto-clear timer duration (milliseconds)
    private static final int SUCCESS_DISPLAY_DURATION = 5000;
    
    private JButton evaluateButton;
    private Canvas myView;
    private JTextField expressionField;
    private JPanel buttonContainer;
    private JLabel statusLabel;
    private JPanel statusBar;
    private Timer autoClearTimer;

    private List<String> history = new ArrayList<>();
    private int historyIndex = -1;

    /**
     * Creates a modern styled panel that will update the given canvas.
     * 
     * @param view the Canvas that the panel's buttons update
     */
    public ButtonPanel(Canvas view) {
        myView = view;
        
        setBackground(PicassoTheme.BG_DARK);
        setLayout(new BorderLayout());
        
        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(PicassoTheme.BG_DARK);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, PicassoTheme.PADDING, PicassoTheme.PADDING, PicassoTheme.PADDING));
        
        // Header
        JPanel header = PicassoTheme.createHeader("Picasso", "Create beautiful mathematical art");
        contentPanel.add(header);
        
        // Expression input section
        JPanel inputSection = createInputSection();
        contentPanel.add(inputSection);
        
        contentPanel.add(Box.createVerticalStrut(PicassoTheme.PADDING_SMALL));
        
        // Buttons section
        JPanel buttonSection = createButtonSection();
        contentPanel.add(buttonSection);
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Status bar (will be added to Frame separately)
        statusLabel = new JLabel(" ");
        statusBar = PicassoTheme.createStatusBar(statusLabel);
        
        // Initialize auto-clear timer
        autoClearTimer = new Timer(SUCCESS_DISPLAY_DURATION, e -> clearStatus());
        autoClearTimer.setRepeats(false);
    }
    
    private JPanel createInputSection() {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setBackground(PicassoTheme.BG_DARK);
        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Label
        JLabel label = PicassoTheme.createLabel("Expression");
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.add(label);
        section.add(Box.createVerticalStrut(6));
        
        // Text field
        expressionField = PicassoTheme.createTextField(50);
        expressionField.setAlignmentX(Component.LEFT_ALIGNMENT);
        expressionField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        
        // Placeholder text behavior
        expressionField.setForeground(PicassoTheme.TEXT_MUTED);
        expressionField.setText("sin(x) + cos(y)");
        expressionField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (expressionField.getText().equals("sin(x) + cos(y)")) {
                    expressionField.setText("");
                    expressionField.setForeground(PicassoTheme.TEXT_PRIMARY);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (expressionField.getText().isEmpty()) {
                    expressionField.setForeground(PicassoTheme.TEXT_MUTED);
                    expressionField.setText("sin(x) + cos(y)");
                }
            }
        });
        
        // Enter key triggers evaluate
        expressionField.addActionListener(e -> {
            if (evaluateButton != null) {
                evaluateButton.doClick();
            }
        });

        // Clear status on typing + history navigation
        expressionField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                // Don't interfere with Ctrl shortcuts (like Ctrl+A, Ctrl+C, etc.)
                if (e.isControlDown() || e.isMetaDown()) {
                    return;
                }
                
                if (expressionField.getForeground().equals(PicassoTheme.TEXT_MUTED)) {
                    expressionField.setText("");
                    expressionField.setForeground(PicassoTheme.TEXT_PRIMARY);
                }
                clearStatus();
            }

            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                
                // Handle Ctrl+A / Cmd+A for select all
                if ((e.isControlDown() || e.isMetaDown()) && code == KeyEvent.VK_A) {
                    expressionField.selectAll();
                    return;
                }
                
                // History navigation with up/down arrows
                if (code == KeyEvent.VK_UP) {
                    if (historyIndex > 0) {
                        historyIndex--;
                        expressionField.setForeground(PicassoTheme.TEXT_PRIMARY);
                        expressionField.setText(history.get(historyIndex));
                    }
                    e.consume(); // Prevent default behavior
                } else if (code == KeyEvent.VK_DOWN) {
                    if (historyIndex < history.size() - 1) {
                        historyIndex++;
                        expressionField.setForeground(PicassoTheme.TEXT_PRIMARY);
                        expressionField.setText(history.get(historyIndex));
                    } else {
                        historyIndex = history.size();
                        expressionField.setText("");
                    }
                    e.consume(); // Prevent default behavior
                }
            }
        });
        
        section.add(expressionField);
        
        // Help text
        JLabel helpText = new JLabel("Press Enter to evaluate • Use ↑↓ for history");
        helpText.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        helpText.setForeground(PicassoTheme.TEXT_MUTED);
        helpText.setAlignmentX(Component.LEFT_ALIGNMENT);
        helpText.setBorder(BorderFactory.createEmptyBorder(6, 2, 0, 0));
        section.add(helpText);
        
        return section;
    }
    
    private JPanel createButtonSection() {
        buttonContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttonContainer.setBackground(PicassoTheme.BG_DARK);
        buttonContainer.setAlignmentX(Component.LEFT_ALIGNMENT);
        return buttonContainer;
    }

    /**
     * Adds an expression to the history after successful evaluation.
     */
    public void addToHistory(String expr) {
        if (expr != null && !expr.trim().isEmpty() && !expr.equals("sin(x) + cos(y)")) {
            if (history.isEmpty() || !history.get(history.size() - 1).equals(expr)) {
                history.add(expr);
            }
            historyIndex = history.size();
        }
    }

    /**
     * Returns the status label component.
     */
    public JLabel getStatusLabel() {
        return statusLabel;
    }
    
    /**
     * Returns the status bar panel.
     */
    public JPanel getStatusBar() {
        return statusBar;
    }

    /**
     * Returns the current status/error text.
     */
    public String getErrorText() {
        return statusLabel.getText();
    }

    /**
     * Returns the current expression text from the input field.
     */
    public String getExpressionText() {
        String text = expressionField.getText();
        if (text.equals("sin(x) + cos(y)") && expressionField.getForeground().equals(PicassoTheme.TEXT_MUTED)) {
            return "";
        }
        return text;
    }

    /**
     * Sets the text in the input field.
     */
    public void setExpressionText(String text) {
        expressionField.setForeground(PicassoTheme.TEXT_PRIMARY);
        expressionField.setText(text);
    }

    /**
     * Adds a command as a button with the given text.
     */
    public void add(String buttonText, final Command<Pixmap> action) {
        JButton button;
        
        // Primary style for Evaluate button
        if (buttonText.equalsIgnoreCase("Evaluate")) {
            button = PicassoTheme.createPrimaryButton("▶ " + buttonText);
            evaluateButton = button;
        } else {
            button = PicassoTheme.createSecondaryButton(buttonText);
        }

        button.addActionListener(e -> {
            action.execute(myView.getPixmap());
            myView.refresh();
        });

        buttonContainer.add(button);
    }

    /**
     * Adds a named command as a button using the command's name.
     */
    public void add(NamedCommand<Pixmap> action) {
        add(action.getName(), action);
    }

    /**
     * Clears the status message.
     */
    public void clearStatus() {
        autoClearTimer.stop();
        statusLabel.setText(" ");
        statusLabel.setForeground(PicassoTheme.TEXT_SECONDARY);
    }

    /**
     * Displays an error message with appropriate styling.
     */
    public void displayError(String msg) {
        autoClearTimer.stop();
        statusLabel.setForeground(PicassoTheme.ERROR);
        statusLabel.setText("✗ " + msg);
    }

    /**
     * Displays an error with a specific error type for better context.
     */
    public void displayError(ErrorType errorType, String msg) {
        displayError(errorType.getDisplayName() + ": " + msg);
    }

    /**
     * Displays a success message that auto-clears after a few seconds.
     */
    public void displayStatus(String msg) {
        autoClearTimer.stop();
        statusLabel.setForeground(PicassoTheme.SUCCESS);
        statusLabel.setText("✓ " + msg);
        autoClearTimer.restart();
    }

    /**
     * Displays a warning message (non-critical issues).
     */
    public void displayWarning(String msg) {
        autoClearTimer.stop();
        statusLabel.setForeground(PicassoTheme.WARNING);
        statusLabel.setText("⚠ " + msg);
    }

    /**
     * Displays an informational message.
     */
    public void displayInfo(String msg) {
        autoClearTimer.stop();
        statusLabel.setForeground(PicassoTheme.INFO);
        statusLabel.setText("ℹ " + msg);
        autoClearTimer.restart();
    }

    /**
     * Displays debug information for a clicked point on the canvas.
     */
    public void displayDebug(Point clickPoint, Pixmap pixmap) {
        Color pointColor = pixmap.getColor(clickPoint.x, clickPoint.y);

        double scaledX = ((2.0 * clickPoint.x) / pixmap.getSize().width) - 1;
        double scaledY = ((2.0 * clickPoint.y) / pixmap.getSize().height) - 1;

        double r = pointColor.getRed() / 127.5 - 1;
        double g = pointColor.getGreen() / 127.5 - 1;
        double b = pointColor.getBlue() / 127.5 - 1;

        String msg = String.format("Point (%.2f, %.2f) → RGB [%.2f, %.2f, %.2f]",
                scaledX, scaledY, r, g, b);

        if (scaledX >= -1 && scaledX <= 1 && scaledY >= -1 && scaledY <= 1) {
            autoClearTimer.stop();
            statusLabel.setForeground(PicassoTheme.ACCENT_PRIMARY);
            statusLabel.setText("📍 " + msg);
        }
    }
}
