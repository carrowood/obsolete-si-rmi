/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Dialogs.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;


import java.lang.reflect.InvocationTargetException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public class Dialogs {

	/**
	 *  Show a yes/no/cancel dialog and return the result.
	 *
	 * @param  title  Title of Dialog
	 * @param  text   Text of the dialog
	 * @return        The Confirm value
	 */

	public static int getConfirm(String title, String text) {
		ConfirmHelper confirmHelper = new ConfirmHelper(title, text,
				JOptionPane.YES_NO_CANCEL_OPTION);

		if(SwingUtilities.isEventDispatchThread()) {
			confirmHelper.run();
		} else {
			try {
				SwingUtilities.invokeAndWait(confirmHelper);
			} catch(InterruptedException ex) {
				// Do nothing
			} catch(InvocationTargetException ex) {
				// Do nothing
			}
		}

		return confirmHelper.get();
	}


	/**
	 *  Show an option dialog and return the result.
	 *
	 * @param  title          Title of Dialog
	 * @param  text           Text of the dialog
	 * @param  options
	 * @param  defaultOption  Description of Parameter
	 * @return                The Option value
	 */

	public static int getOption(String title, String text, Object[] options,
			Object defaultOption) {
		OptionHelper optionHelper = new OptionHelper(title, text, options,
				defaultOption);

		if(SwingUtilities.isEventDispatchThread()) {
			optionHelper.run();
		} else {
			try {
				SwingUtilities.invokeAndWait(optionHelper);
			} catch(InterruptedException ex) {
				// Do nothing
			} catch(InvocationTargetException ex) {
				// Do nothing
			}
		}

		return optionHelper.get();
	}


	/**
	 *  Show an error dialog.
	 *
	 * @param  title  Title of Dialog
	 * @param  text   Text of the dialog
	 */

	public static void showError(String title, String text) {
		MessageHelper messageHelper = new MessageHelper(title, text,
				JOptionPane.ERROR_MESSAGE);

		if(SwingUtilities.isEventDispatchThread()) {
			messageHelper.run();
		} else {
			try {
				SwingUtilities.invokeAndWait(messageHelper);
			} catch(InterruptedException ex) {
				// Do nothing
			} catch(InvocationTargetException ex) {
				// Do nothing
			}
		}
	}


	/**
	 *  Show a warning dialog.
	 *
	 * @param  title  Title of Dialog
	 * @param  text   Text of the dialog
	 */

	public static void showWarning(String title, String text) {
		MessageHelper messageHelper = new MessageHelper(title, text,
				JOptionPane.WARNING_MESSAGE);

		if(SwingUtilities.isEventDispatchThread()) {
			messageHelper.run();
		} else {
			try {
				SwingUtilities.invokeAndWait(messageHelper);
			} catch(InterruptedException ex) {
				// Do nothing
			} catch(InvocationTargetException ex) {
				// Do nothing
			}
		}
	}


	/**
	 *  Show an information dialog.
	 *
	 * @param  title  Title of Dialog
	 * @param  text   Text of the dialog
	 */

	public static void showInformation(String title, String text) {
		MessageHelper messageHelper = new MessageHelper(title, text,
				JOptionPane.INFORMATION_MESSAGE);

		if(SwingUtilities.isEventDispatchThread()) {
			messageHelper.run();
		} else {
			try {
				SwingUtilities.invokeAndWait(messageHelper);
			} catch(InterruptedException ex) {
				// Do nothing
			} catch(InvocationTargetException ex) {
				// Do nothing
			}
		}
	}


	/**
	 *  Superclass of message and confirm helpers.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private static class Helper {
		protected String title = null;
		protected String text = null;
		protected int type = 0;


		/**
		 *  Constructor for the Helper object
		 *
		 * @param  title  Title of Dialog
		 * @param  text   Text of the dialog
		 * @param  type
		 */
		protected Helper(String title, String text, int type) {
			this.title = title;
			this.text = text;
			this.type = type;
		}
	}


	/**
	 *  Message display helper class. Each message dialog uses an instance of this
	 *  which it passes to invokeAndWait to make sure JOptionPane is called from
	 *  the event thread.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private static class MessageHelper extends Helper implements Runnable {
		/**
		 *  Constructor for the MessageHelper object
		 *
		 * @param  title  Title of Dialog
		 * @param  text   Text of the dialog
		 * @param  type
		 */
		public MessageHelper(String title, String text, int type) {
			super(title, text, type);
		}


		/**
		 *  Main processing method for the MessageHelper object
		 */
		public void run() {
			JOptionPane.showMessageDialog(null, text, title, type);
		}
	}


	private static class ConfirmHelper extends Helper implements Runnable {
		private int result = 0;


		/**
		 *  Constructor for the ConfirmHelper object
		 *
		 * @param  title  Title of Dialog
		 * @param  text   Text of the dialog
		 * @param  type
		 */
		public ConfirmHelper(String title, String text, int type) {
			super(title, text, type);
		}


		public int get() {
			return result;
		}


		/**
		 *  Main processing method for the ConfirmHelper object
		 */
		public void run() {
			result = JOptionPane.showConfirmDialog(null, text, title, type);
		}
	}


	private static class OptionHelper extends Helper implements Runnable {
		Object[] options = null;
		Object defaultOption = null;
		private int result = 0;


		/**
		 *  Constructor for the OptionHelper object
		 *
		 * @param  title          Title of Dialog
		 * @param  text           Text of the dialog
		 * @param  options
		 * @param  defaultOption
		 */
		public OptionHelper(String title, String text, Object[] options,
				Object defaultOption) {
			super(title, text, 0);
			this.options = options;
			this.defaultOption = defaultOption;
		}


		public int get() {
			return result;
		}


		/**
		 *  Main processing method for the OptionHelper object
		 */
		public void run() {
			result = JOptionPane.showOptionDialog(null,
					text, title, JOptionPane.DEFAULT_OPTION,
					JOptionPane.WARNING_MESSAGE, null, options, defaultOption);
		}
	}
}

