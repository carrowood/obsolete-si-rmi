/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ExceptionDialog.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public class ExceptionDialog extends JDialog {
	private JTextArea textArea = new JTextArea();


	/**
	 *  Constructor for the ExceptionDialog object
	 *
	 * @param  ex
	 * @param  quitOnExit  Should the program exit when this dialog is dismissed?
	 */
	public ExceptionDialog(Throwable ex, boolean quitOnExit) {
		createComponents();
		showTrace(ex);

		if(quitOnExit) {
			addWindowListener(new DeadlyWindowListener());
		}
	}


	/**
	 *  Constructor for the ExceptionDialog object
	 *
	 * @param  ex
	 */
	public ExceptionDialog(Throwable ex) {
		this(ex, false);
	}


	/**
	 *  Builds and does the layout
	 */
	private void createComponents() {
		JScrollPane textScroller = new JScrollPane(textArea);
		getContentPane().add(textScroller, BorderLayout.CENTER);
		textArea.setEditable(false);
		pack();
		setSize(new Dimension(600, 400));
		setVisible(true);
	}


	/**
	 *  Prints stack trace
	 *
	 * @param  ex  Description of Parameter
	 */
	private void showTrace(Throwable ex) {
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(os);
		ex.printStackTrace(ps);
		textArea.setText(os.toString());
		ps.close();
		setTitle("Serious error");
	}


	/**
	 *  Description of the Class
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */
	private class DeadlyWindowListener extends WindowAdapter {
		/**
		 *  Description of the Method
		 *
		 * @param  evt  Description of Parameter
		 */
		public void windowClosing(WindowEvent evt) {
			System.exit(0);
		}
	}
}

