/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ButtonView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JFrame;
import javax.swing.JToolBar;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class ButtonView extends DialogView {
	protected ButtonPanel buttonPanel = new ButtonPanel();


	/**
	 *  Construct a ButtonView with the specified frame as the parent.
	 *
	 * @param  parent  parent frame.
	 * @param  modal   true for a modal dialog, false for non-modal.
	 */

	public ButtonView(JFrame parent, boolean modal) {
		super(parent, modal);
		Container container = content.getContentPane();
		container.setLayout(new GridBagLayout());
		GridBagConstraints constraints = new GridBagConstraints();

		constraints.gridx = 0;
		constraints.gridy = 1;
		constraints.insets = new Insets(4, 4, 4, 4);
		constraints.fill = GridBagConstraints.NONE;
		constraints.weightx = 0.0;
		constraints.weighty = 0.0;
		constraints.anchor = GridBagConstraints.WEST;
		container.add(buttonPanel, constraints);
	}


	/**
	 *  Button panel has a grid layout so all the buttons are the same size. This
	 *  is best packed into a FlowLayout or a GridBagLayout with no fill
	 *  constraints. This is only used for a horizontal row of buttons, eg at the
	 *  bottom of a dialog.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	protected class ButtonPanel extends JToolBar {
		/**
		 *  Constructor for the ButtonPanel object
		 */
		public ButtonPanel() {
			this.setLayout(new GridLayout(1, 0, 4, 4));
			setFloatable(false);
		}
	}
}

