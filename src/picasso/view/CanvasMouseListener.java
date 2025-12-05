package picasso.view;

import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import picasso.model.Pixmap;

/**
 * Listener object for mouse events in the canvas
 *
 * @author Kidus Tegene
 */
public class CanvasMouseListener implements MouseListener {

	/*
	 * If a mouse is pressed. We use this event to show the debug values on the status bar
	 */
	public void mousePressed(MouseEvent e) {
		Point clickPoint = e.getPoint();
		Pixmap pixmap = Frame.getCanvas().getPixmap();

		// We just display the debug information in the status bar
		Frame.getButtonPanel().displayDebug(clickPoint, pixmap);
	}


	/*
	 * If mouse is clicked. For now its not useful but we must write it.
	 */
	public void mouseReleased(MouseEvent e) {
	}

	/*
	 * If mouse is clicked. For now its not useful but we must write it.
	 */
	public void mouseClicked(MouseEvent e) {}

	/*
	 * If mouse exists canvas. For now its not useful but we must write it.
	 */
	public void mouseExited(MouseEvent e) {}

	/*
	 * If mouse enters canvas. For now its not useful but we must write it.
	 */
	public void mouseEntered(MouseEvent e) {}
}
