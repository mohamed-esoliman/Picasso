package picasso.view;

import java.awt.*;
import java.util.List;
import javax.swing.*;

/**
 * Modern styled window for displaying infix to postfix conversion steps.
 * Provides a learning mode that shows step-by-step expression conversion.
 * 
 * @author Mohamed Soliman
 */
public class LearningDisplay {

    public static void show(String expression, List<String> steps, Component parent) {
        // Build the content
        StringBuilder output = new StringBuilder();
        
        output.append("Converting: ").append(expression).append("\n\n");
        output.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
        output.append("ALGORITHM: Shunting-Yard (Infix → Postfix)\n\n");
        output.append("• Operands go directly to output\n");
        output.append("• Operators go to stack based on precedence\n");
        output.append("• Higher precedence operators pop lower ones\n\n");
        output.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
        output.append("STEP-BY-STEP CONVERSION:\n\n");
        
        int stepNum = 1;
        for (String step : steps) {
            output.append(String.format("%2d. %s\n\n", stepNum++, step));
        }

        // Create the frame with modern styling
        JFrame frame = new JFrame("📚 Learning Mode");
        frame.setSize(750, 550);
        frame.setResizable(true);
        frame.setMinimumSize(new Dimension(500, 400));
        frame.getContentPane().setBackground(PicassoTheme.BG_DARK);
        frame.setLayout(new BorderLayout());
        
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PicassoTheme.BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(20, 24, 12, 24));
        
        JLabel titleLabel = new JLabel("Expression Parsing");
        titleLabel.setFont(PicassoTheme.FONT_TITLE);
        titleLabel.setForeground(PicassoTheme.TEXT_PRIMARY);
        
        JLabel subtitleLabel = new JLabel("Understanding how Picasso converts your expression");
        subtitleLabel.setFont(PicassoTheme.FONT_SUBTITLE);
        subtitleLabel.setForeground(PicassoTheme.TEXT_MUTED);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(PicassoTheme.BG_DARK);
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(subtitleLabel);
        
        header.add(titlePanel, BorderLayout.CENTER);
        
        // Expression badge
        JPanel exprPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 8));
        exprPanel.setBackground(PicassoTheme.BG_DARK);
        
        JLabel exprBadge = new JLabel("  " + expression + "  ");
        exprBadge.setFont(new Font("JetBrains Mono", Font.BOLD, 14));
        exprBadge.setForeground(PicassoTheme.TEXT_PRIMARY);
        exprBadge.setBackground(PicassoTheme.ACCENT_PRIMARY);
        exprBadge.setOpaque(true);
        exprBadge.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        
        exprPanel.add(exprBadge);
        
        JPanel headerContent = new JPanel();
        headerContent.setLayout(new BoxLayout(headerContent, BoxLayout.Y_AXIS));
        headerContent.setBackground(PicassoTheme.BG_DARK);
        headerContent.add(titlePanel);
        headerContent.add(exprPanel);
        
        header.add(headerContent, BorderLayout.CENTER);
        
        // Text area
        JTextArea textArea = new JTextArea(output.toString());
        textArea.setBackground(PicassoTheme.BG_INPUT);
        textArea.setForeground(PicassoTheme.TEXT_PRIMARY);
        textArea.setFont(new Font("JetBrains Mono", Font.PLAIN, 13));
        textArea.setLineWrap(false);
        textArea.setEditable(false);
        textArea.setCaretColor(PicassoTheme.ACCENT_PRIMARY);
        textArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        // Scroll pane
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setBackground(PicassoTheme.BG_DARK);
        scroll.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 24, 16, 24),
            new PicassoTheme.RoundedBorder(8, PicassoTheme.BORDER)
        ));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        
        // Style the scrollbars
        styleScrollBar(scroll.getVerticalScrollBar());
        styleScrollBar(scroll.getHorizontalScrollBar());
        
        // Footer with close button
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(PicassoTheme.BG_DARK);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 24, 16, 24));
        
        JButton closeButton = PicassoTheme.createSecondaryButton("Close");
        closeButton.addActionListener(e -> frame.dispose());
        footer.add(closeButton);

        frame.add(header, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);
        
        frame.setLocationRelativeTo(parent);
        frame.setVisible(true);
    }
    
    private static void styleScrollBar(JScrollBar scrollBar) {
        scrollBar.setBackground(PicassoTheme.BG_DARK);
        scrollBar.setForeground(PicassoTheme.BG_LIGHT);
        scrollBar.setBorder(BorderFactory.createEmptyBorder());
    }
}
