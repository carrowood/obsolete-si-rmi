/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: PanelView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

import javax.swing.JPanel;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class PanelView extends View {
	protected JPanel content = null;


	/**
	 *  Constructor for the PanelView object
	 */
	public PanelView() {
		content = new JPanel();
	}


	/**
	 *  Gets the Content attribute of the PanelView object
	 *
	 * @return    The Content value
	 */
	public JPanel getContent() {
		return content;
	}
}
