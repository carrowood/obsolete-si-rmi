/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: FrameView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JFrame;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class FrameView extends View {

	protected JFrame content = null;
	protected AllActionListener actionListener = null;


	/**
	 *  Constructor for the FrameView object
	 */
	public FrameView() {
		content = new JFrame();
		content.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		actionListener = new AllActionListener();
	}


	/**
	 *  Gets the Content attribute of the FrameView object
	 *
	 * @return    The Content value
	 */
	public JFrame getContent() {
		return content;
	}


	public void moveToCenter() {
		/*
		 *  Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
		 *  int w = content.getSize().width;
		 *  int h = content.getSize().height;
		 *  int x = (dim.width-w)/2;
		 *  int y = (dim.height-h)/2;
		 *  content.setBounds(x, y, w, h);
		 */
		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
		int height = content.getSize().height;
		int width = content.getSize().width;

		content.setLocation((screen.width - width) / 2, (screen.height - height) / 2);
	}


	/**
	 *  Hides this Frame.
	 */
	public void closeDialog() {
		content.setVisible(false);
		cleanUp();
		((JFrame) content).dispose();
	}


	public void moveToTopRight() {
		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
		int height = content.getSize().height;
		int width = content.getSize().width;
		int x = (int) ((screen.width - width) * 0.98);
		int y = (int) ((screen.height - height) * 0.02);
		content.setLocation(x, y);
	}


	/**
	 *  FrameView has one instance of this. It listens to all button and menu
	 *  action events and passes these on to the controller.
	 *
	 * @author     carrowood
	 * @created    May 3, 2001
	 */

	private class AllActionListener implements ActionListener {
		/**
		 *  Description of the Method
		 *
		 * @param  event  The action event performed
		 */
		public void actionPerformed(ActionEvent event) {
			fireEvent(event.getActionCommand());
		}
	}
}

