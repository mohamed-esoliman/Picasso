package picasso.view.commands;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import picasso.generator.StringExpressionGenerator;
import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.view.ButtonPanel;
import picasso.view.PicassoTheme;

/**
 * Command that generates a Picasso expression from user-provided text.
 * The same input text will always produce the same expression.
 * 
 * @author Mohamed Soliman
 */
public class StringExpressionCommand implements Command<Pixmap> {

    private ButtonPanel buttonPanel;
    private Evaluator evaluator;
    private StringExpressionGenerator generator;

    /**
     * Creates a new StringExpressionCommand
     * 
     * @param buttonPanel the ButtonPanel to display the expression
     * @param evaluator  the Evaluator to evaluate the expression
     */
    public StringExpressionCommand(ButtonPanel buttonPanel, Evaluator evaluator) {
        this.buttonPanel = buttonPanel;
        this.evaluator = evaluator;
        this.generator = new StringExpressionGenerator();
    }

    /**
     * Prompts user for text, generates expression, displays it, and evaluates it
     * 
     * @param target the Pixmap to render the expression onto
     */
    @Override
    public void execute(Pixmap target) {
        String input = showStyledInputDialog();

        // User cancelled
        if (input == null) {
            return;
        }

        if (input.trim().isEmpty()) {
            buttonPanel.displayError("Text cannot be empty");
            return;
        }

        String expression = generator.generate(input);
        buttonPanel.setExpressionText(expression);
        buttonPanel.displayStatus("Generated expression from: \"" + input.trim() + "\"");
        evaluator.execute(target);
    }
    
    /**
     * Shows a custom styled input dialog matching the app theme.
     */
    private String showStyledInputDialog() {
        // Create the dialog
        JDialog dialog = new JDialog((Frame) null, "Text to Art", true);
        dialog.setUndecorated(true);
        dialog.getRootPane().setBorder(BorderFactory.createLineBorder(PicassoTheme.BORDER, 1));
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(PicassoTheme.BG_DARK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        
        // Header with icon
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        headerPanel.setBackground(PicassoTheme.BG_DARK);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel iconLabel = new JLabel("✨");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setForeground(PicassoTheme.ACCENT_PRIMARY);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(PicassoTheme.BG_DARK);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));
        
        JLabel titleLabel = new JLabel("Text to Art");
        titleLabel.setFont(PicassoTheme.FONT_TITLE);
        titleLabel.setForeground(PicassoTheme.TEXT_PRIMARY);
        
        JLabel subtitleLabel = new JLabel("Transform any text into unique art");
        subtitleLabel.setFont(PicassoTheme.FONT_SUBTITLE);
        subtitleLabel.setForeground(PicassoTheme.TEXT_MUTED);
        
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(2));
        titlePanel.add(subtitleLabel);
        
        headerPanel.add(iconLabel);
        headerPanel.add(titlePanel);
        
        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        
        // Description
        JLabel descLabel = new JLabel("<html><body style='width: 280px'>" +
                "Enter any text below — your name, a phrase, anything! " +
                "The same text always creates the same unique pattern.</body></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(PicassoTheme.TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(descLabel);
        mainPanel.add(Box.createVerticalStrut(16));
        
        // Input field label
        JLabel inputLabel = PicassoTheme.createLabel("Your Text");
        inputLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(inputLabel);
        mainPanel.add(Box.createVerticalStrut(6));
        
        // Input field
        JTextField inputField = PicassoTheme.createTextField(30);
        inputField.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        
        // Placeholder
        inputField.setForeground(PicassoTheme.TEXT_MUTED);
        inputField.setText("e.g., Mohamed Soliman");
        inputField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (inputField.getText().equals("e.g., Mohamed Soliman")) {
                    inputField.setText("");
                    inputField.setForeground(PicassoTheme.TEXT_PRIMARY);
                }
                inputField.selectAll();
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (inputField.getText().isEmpty()) {
                    inputField.setForeground(PicassoTheme.TEXT_MUTED);
                    inputField.setText("e.g., Mohamed Soliman");
                }
            }
        });
        
        // Add Ctrl+A / Cmd+A support for select all
        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if ((e.isControlDown() || e.isMetaDown()) && e.getKeyCode() == KeyEvent.VK_A) {
                    inputField.selectAll();
                }
            }
        });
        
        mainPanel.add(inputField);
        mainPanel.add(Box.createVerticalStrut(8));
        
        // Examples
        JLabel examplesLabel = new JLabel("Try: your name, favorite quote, or random words");
        examplesLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        examplesLabel.setForeground(PicassoTheme.TEXT_MUTED);
        examplesLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(examplesLabel);
        mainPanel.add(Box.createVerticalStrut(24));
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setBackground(PicassoTheme.BG_DARK);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        
        final String[] result = {null};
        
        JButton cancelButton = PicassoTheme.createSecondaryButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());
        
        JButton generateButton = PicassoTheme.createPrimaryButton("✨ Generate Art");
        generateButton.addActionListener(e -> {
            String text = inputField.getText();
            if (!text.equals("e.g., Mohamed Soliman") && !text.trim().isEmpty()) {
                result[0] = text;
            } else {
                result[0] = "";
            }
            dialog.dispose();
        });
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(generateButton);
        
        mainPanel.add(buttonPanel);
        
        // Enter key triggers generate
        inputField.addActionListener(e -> generateButton.doClick());
        
        // Escape key closes dialog
        dialog.getRootPane().registerKeyboardAction(
            e -> dialog.dispose(),
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );
        
        dialog.add(mainPanel);
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        
        // Focus the input field after dialog is visible
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                inputField.requestFocusInWindow();
            }
        });
        
        dialog.setVisible(true);
        
        return result[0];
    }
}
