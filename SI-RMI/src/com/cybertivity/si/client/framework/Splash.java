/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Splash.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.MediaTracker;
import java.awt.Toolkit;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JWindow;

class Splash extends JWindow {
	/**
	 *  Constructor for the Splash object
	 *
	 * @param  filePath  Description of Parameter
	 */
	public Splash(String filePath) {
		getContentPane().add(new SplashPanel(filePath), BorderLayout.CENTER);
		pack();

		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
		int height = getHeight();
		int width = getWidth();

		setLocation((screen.width - width) / 2, (screen.height - height) / 2);
		setVisible(true);
	}


	private class SplashPanel extends JPanel {
		/**
		 *  Constructor for the SplashPanel object
		 *
		 * @param  filePath  Description of Parameter
		 */
		public SplashPanel(String filePath) {
			this.setBorder(BorderFactory.createLineBorder(Color.black));
			this.setLayout(new BorderLayout());

			ImageIcon i =
					new ImageIcon(this.getClass().getResource(filePath));
			JLabel label = new JLabel(i);
			this.add(label, BorderLayout.CENTER);

			MediaTracker tracker = new MediaTracker(label);
			tracker.addImage(i.getImage(), 0);

			try {
				tracker.waitForAll();
			} catch(InterruptedException ex) {
				// Do nothing
			}
		}
	}
}
