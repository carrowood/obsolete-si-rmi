/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: TabDialogView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class TabDialogView extends ButtonView {
	protected JTabbedPane tabbedPane = new JTabbedPane();


	public TabDialogView(JFrame parent, boolean modal) {
		super(parent, modal);
		GridBagConstraints constraints = new GridBagConstraints();

		constraints.fill = GridBagConstraints.BOTH;
		constraints.gridx = 0;
		constraints.gridy = 0;
		constraints.insets = new Insets(4, 4, 4, 4);
		constraints.fill = GridBagConstraints.BOTH;
		constraints.weightx = 1.0;
		constraints.weighty = 1.0;
		content.getContentPane().add(tabbedPane, constraints);
	}


	/**
	 *  Add a tab to the tab set.
	 *
	 * @param  label      the label for the new tab.
	 * @param  component  The feature to be added to the Tab attribute
	 */

	public void addTab(String label, Component component) {
		tabbedPane.add(label, component);
	}
}
