package picasso.view.commands;

import javax.swing.JFileChooser;

import picasso.model.Pixmap;
import picasso.util.FileCommand;
import picasso.view.Frame;

/**
 * Saves the current image to a file.
 * 
 * @author Mohamed Soliman
 */
public class Writer extends FileCommand<Pixmap> {
	
	public Writer() {
		super(JFileChooser.SAVE_DIALOG);
	}

	public void execute(Pixmap target) {
		String fileName = getFileName();
		if (fileName != null) {
			boolean success = target.write(fileName);
			if (success) {
				// Extract just the filename for display
				int lastSlash = Math.max(fileName.lastIndexOf('/'), fileName.lastIndexOf('\\'));
				String baseName = lastSlash >= 0 ? fileName.substring(lastSlash + 1) : fileName;
				Frame.getButtonPanel().displayStatus("Image saved: " + baseName);
			}
		}
	}
}
