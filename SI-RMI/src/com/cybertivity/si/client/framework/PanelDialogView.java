/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: PanelDialogView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class PanelDialogView extends ButtonView {
	protected JPanel panel = new JPanel();


	/**
	 *  Constructor for the PanelDialogView object
	 *
	 * @param  parent  Parent of this
	 * @param  modal   Is it modal?
	 */
	public PanelDialogView(JFrame parent, boolean modal) {
		super(parent, modal);
		panel.setBorder(BorderFactory.createEtchedBorder());
		panel.setLayout(new BorderLayout());

		GridBagConstraints constraints = new GridBagConstraints();

		constraints.fill = GridBagConstraints.BOTH;
		constraints.gridx = 0;
		constraints.gridy = 0;
		constraints.insets = new Insets(4, 4, 4, 4);
		constraints.weightx = 1.0;
		constraints.weighty = 1.0;
		content.getContentPane().add(panel, constraints);
	}
}
