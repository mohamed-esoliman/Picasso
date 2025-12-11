package picasso.view.commands;

import java.awt.Dimension;

import javax.swing.JFileChooser;

import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Opens the chosen image file and displays it in the Pixmap target.
 * 
 * @author Mohamed Soliman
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
				e.printStackTrace();
			}
		}
		target.setSize(sizeBefore);
	}
}
