package picasso.view;

import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import picasso.model.Pixmap;

/**
 * Listener object for mouse events in the canvas.
 * Displays debug information (coordinates and colors) when the canvas is clicked.
 *
 * @author Mohamed Soliman
 */
public class CanvasMouseListener implements MouseListener {

	/**
	 * Handles mouse press events by displaying debug values on the status bar.
	 * 
	 * @param e the mouse event
	 */
	@Override
	public void mousePressed(MouseEvent e) {
		Point clickPoint = e.getPoint();
		Pixmap pixmap = Frame.getCanvas().getPixmap();
		Frame.getButtonPanel().displayDebug(clickPoint, pixmap);
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}
}

