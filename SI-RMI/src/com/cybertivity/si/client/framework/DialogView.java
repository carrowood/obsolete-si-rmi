/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: DialogView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;
import java.awt.Dimension;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JDialog;
import javax.swing.JFrame;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class DialogView extends View {
	protected JDialog content = null;
	protected AllActionListener actionListener = null;


	/**
	 *  Constructor for the DialogView object
	 */
	public DialogView() {
		this(null, true);
	}


	/**
	 *  Constructor for the DialogView object
	 *
	 * @param  parent  Parent of this dialog
	 * @param  modal   Should this be modal?
	 */
	public DialogView(JFrame parent, boolean modal) {
		content = new JDialog(parent, modal);
		actionListener = new AllActionListener();

		WindowAdapter windowAdapter =
			new WindowAdapter() {
				public void windowClosing(WindowEvent event) {
					fireEvent("cancel");
				}
			};

		content.addWindowListener(windowAdapter);
	}


	/**
	 *  Show or hide the dialog.
	 *
	 * @param  visible  true to show the dialog, false to hide it.
	 */

	public void setVisible(boolean visible) {
		content.setVisible(visible);
	}


	/**
	 *  Return my content -- the JDialog instance.
	 *
	 * @return    The Content value
	 */

	public JDialog getContent() {
		return content;
	}


	/**
	 *  Get the dialog's visible state.
	 *
	 * @return    true if the dialog is visible.
	 */

	public boolean isVisible() {
		return content.isVisible();
	}


	/**
	 *  Destroy myself.
	 */

	public void closeDialog() {
		content.setVisible(false);
		cleanUp();
		((JDialog) content).dispose();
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
	 *  DialogView has one instance of this. It listens to all button and menu
	 *  action events and passes them to the controller.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class AllActionListener implements ActionListener {
		public void actionPerformed(ActionEvent event) {
			fireEvent(event.getActionCommand());
		}
	}


	/**
	 *  When the window dies, behave like the Cancel button was clicked.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class DeadlyWindowListener extends WindowAdapter {
		public void windowClosing(WindowEvent event) {
			fireEvent("cancel");
		}
	}
}

