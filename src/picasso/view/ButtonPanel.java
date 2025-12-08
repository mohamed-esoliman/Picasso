package picasso.view;

import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JButton;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.util.NamedCommand;
import java.util.ArrayList;              
import java.util.List; 

/**
 * The collection of commands represented as buttons that apply to the active
 * image.
 * 
 * @author Robert C Duvall
 * @author Kriya Shah
 * @author Christian Hindsberg
 * @author Brenda Iradukunda
 */
@SuppressWarnings("serial")
public class ButtonPanel extends JPanel {
	private JButton evaluateButton;//to make enter work 
	private Canvas myView;
	private JTextField expressionField;//for input
	private JLabel statusLabel = new JLabel(" ");//error displaying
	

	private List<String> history = new ArrayList<>();
	private int historyIndex = -1;


	/**
	 * Create panel that will update the given picasso.view.
	 * 
	 * @param view the Canvas that the panel's buttons update
	 */
	    public ButtonPanel(Canvas view) {
	        myView = view;

	        // create and add the expression input box
	        expressionField = new JTextField(25);
	        add(new JLabel("Expression:"));
	        add(expressionField);
	        
	        expressionField.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                if (evaluateButton != null) {
	                    evaluateButton.doClick();
	                }
	            }
	        });
	        //for the error message to not be permanent
	        expressionField.addKeyListener(new java.awt.event.KeyAdapter() {
	            public void keyTyped(java.awt.event.KeyEvent e) {
	                statusLabel.setText(" ");
	            }
	            
	           
	            @Override
		        public void keyPressed(java.awt.event.KeyEvent e) {
		            int code = e.getKeyCode();

		            if (code == java.awt.event.KeyEvent.VK_UP) {
		                // Move backward in history
		                if (historyIndex > 0) {
		                    historyIndex--;
		                    expressionField.setText(history.get(historyIndex));
		                }
		            }
		            else if (code == java.awt.event.KeyEvent.VK_DOWN) {
		                // Move forward in history
		                if (historyIndex < history.size() - 1) {
		                    historyIndex++;
		                    expressionField.setText(history.get(historyIndex));
		                }
		                else {
		                    // Past newest entry → clear field
		                    historyIndex = history.size();
		                    expressionField.setText("");
		                }
		            }
		        }

	            
	        });

	    }
	   
	    // Saves an evaluation after evaluate succeeds
	    public void addToHistory(String expr) {
		    if (expr != null && !expr.trim().isEmpty()) {
		    	if (history.isEmpty() || !history.get(history.size() - 1).equals(expr)) {
		            history.add(expr);
		        }
		        historyIndex = history.size();   
		    }
		}
	    
	    //getter for testing the errordisplay
	    public JLabel getStatusLabel() {
	        return statusLabel;
	    }
	    
		public String getErrorText() {
		    return statusLabel.getText();
		}
	//getter for other functions to get input
	    
	   
	    public String getExpressionText() {
	        return expressionField.getText();
	    }
	    
	    /**
	     * Sets the text in the input.
	     * @param text the text to enter into the input field.
	     */
	    public void setExpressionText(String text) {
	    	expressionField.setText(text);
	    }

	/**
	 * Add the given Command as a button with the given button text. When the button
	 * is clicked, the command is executed and the associated canvas is updated.
	 * 
	 * @param buttonText the text for the button
	 * @param action     the action associated with the new button
	 */
	public void add(String buttonText, final Command<Pixmap> action) {
		JButton button = new JButton(buttonText);
		if (buttonText.equalsIgnoreCase("Evaluate")) {
	        evaluateButton = button;
	    }

	    button.addActionListener(e -> {
	        action.execute(myView.getPixmap());
	        myView.refresh();
	    });

	    add(button);
	}
	

	/**
	 * Add the given Command as a button. The button's text will be the given
	 * command's name.
	 * 
	 * @param action the command associated with the new button
	 */
	public void add(NamedCommand<Pixmap> action) {
		add(action.getName(), action);
	}
	
	//Error-for evaluator
	public void displayError(String msg) {
		statusLabel.setForeground(Color.RED);
	    statusLabel.setText(" " + msg);
	}
	
	/*
	 * Status info for non-errors
	 * Used to let user know if they successfully assign a variable
	 * 
	 * @param msg the string that we display to the user
	 */
	public void displayStatus(String msg) {
		statusLabel.setForeground(Color.GREEN.darker());
	    statusLabel.setText(" " + msg);
	}

}
