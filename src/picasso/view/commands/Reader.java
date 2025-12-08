package picasso.view.commands;

import java.awt.Dimension;

import javax.swing.JFileChooser;

import picasso.Main;
import picasso.model.Pixmap;
import picasso.util.FileCommand;
import picasso.view.Frame;

/**
 * Open the chosen image file and display in the Pixmap target.
 * 
 * @author Robert C Duvall
 */
public class Reader extends FileCommand<Pixmap> {

	/**
	 * Creates a Reader object, which prompts users for image files to open
	 */
	public Reader() {
		super(JFileChooser.OPEN_DIALOG);
	}

	/**
	 * Displays the image file on the given target.
	 */
	public void execute(Pixmap target) {
		Dimension sizeBefore = target.getSize();
		String fileName = getFileName();
		if (fileName != null) {
			try {
				target.read(fileName);
			} catch (Exception e) {
				Frame.getButtonPanel().displayError("File not valid image");
			}
		}
		target.setSize(sizeBefore);
	}
}
