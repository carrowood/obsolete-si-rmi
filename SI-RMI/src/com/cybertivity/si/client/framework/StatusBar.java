/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: StatusBar.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;


import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public class StatusBar extends JPanel {
	private JTextField statusText = new JTextField();


	/**
	 *  Constructor for the StatusBar object
	 */
	public StatusBar() {
		setLayout(new GridBagLayout());

		GridBagConstraints constraints = new GridBagConstraints();

		constraints.fill = GridBagConstraints.HORIZONTAL;
		constraints.anchor = GridBagConstraints.CENTER;
		constraints.weightx = 1.0;

		add(statusText, constraints);
		statusText.setEditable(false);
	}


	/**
	 *  Set the status bar text.
	 *
	 * @param  text  the text to display in the status bar.
	 */

	public void setText(String text) {
		statusText.setText(text);
	}


	/**
	 *  Clear the status bar.
	 */

	public void clear() {
		setText("");
	}
}

