/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ActionFactory.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;


import java.awt.Event;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;

import javax.swing.JComponent;
import javax.swing.JComponent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.border.Border;
import javax.swing.event.EventListenerList;

/**
 *  Factory class to create Action instances.
 *
 * @author     arrowood
 * @created    July 17, 2001
 */

public class ActionFactory {
	protected String imagePath = null;


	/**
	 *  Construct an ActionFactory which will look for button images in the
	 *  specified path.
	 *
	 * @param  path  path to a directory containing button images.
	 */

	public ActionFactory(String path) {
		imagePath = path;
	}


	/**
	 *  Create and return a DefaultAction for the given command.
	 *
	 * @param  command  the name of the command to create.
	 * @return          a DefaultAction for the requested command, <code>null
	 *      </code> if the command is unknown.
	 */

	public DefaultAction createAction(String command) {
		DefaultAction action = null;

		if(command.equals("ok")) {
			action = new OkAction();
		} else if(command.equals("cancel")) {
			action = new CancelAction();
		} else if(command.equals("dismiss")) {
			action = new DismissAction();
		} else if(command.equals("clear")) {
			action = new ClearAction();
		} else if(command.equals("createNew")) {
			action = new CreateNewAction();
		}

		return action;
	}


	/**
	 *  Get an ImageIcon from the given file name.
	 *
	 * @param  fileName  the name of the image file (not the full path).
	 * @return           ImageIcon for the requested file name.
	 */

	protected ImageIcon getIcon(String fileName) {
		String filePath = imagePath + "/" + fileName;
		ImageIcon i = new ImageIcon(getClass().getResource(filePath));

		return i;
	}


	/**
	 *  AbstractAction extension which adds the ability to construct a JMenuItem or
	 *  toolbar button with appropriate text, image etc.
	 *
	 * @author     carrowood
	 * @created    May 3, 2001
	 */

	public class DefaultAction extends AbstractAction {
		private EventListenerList listenerList = null;

		public final static String LARGE_ICON = "LargeIcon";
		public final static String TOOL_TIP = "ToolTip";
		public final static String ACCELERATOR_KEY = "AcceleratorKey";
		public final static String ACTION_COMMAND_KEY = "ActionCommandKey";
		public final static String MNEMONIC_KEY = "MnemonicKey";


		/**
		 *  Constructor for the DefaultAction object
		 *
		 * @param  name  Description of Parameter
		 */
		public DefaultAction(String name) {
			super(name);
		}


		/**
		 *  Get the small icon for this action. This icon is used, for example, in
		 *  menu items.
		 *
		 * @return    the small icon for this action.
		 */

		public ImageIcon getSmallIcon() {
			return (ImageIcon) getValue(Action.SMALL_ICON);
		}


		/**
		 *  Get the large icon for this action. This icon is used, for example, in
		 *  toolbar button.
		 *
		 * @return    the large icon for this action.
		 */

		public ImageIcon getLargeIcon() {
			return (ImageIcon) getValue(LARGE_ICON);
		}


		/**
		 *  Gets the State attribute of the DefaultAction object
		 *
		 * @return    The State value
		 */
		public boolean getState() {
			return false;
		}


		/**
		 *  Construct a menu item for this action and add it to the menu.
		 *
		 * @param  menu  the menu to which the new item is added.
		 * @return       the new menu item.
		 */

		public JMenuItem menuItemFactory(JMenu menu) {
			JMenuItem menuItem = menu.add(this);
			menuItem.setAccelerator
					((KeyStroke) getValue(ACCELERATOR_KEY));

			return menuItem;
		}


		/**
		 *  Contruct a tool button for this action and add it to the toolbar.
		 *
		 * @param  toolBar  the toolbar to which the new button is added.
		 * @return          the new button.
		 */

		public JButton toolButtonFactory(JToolBar toolBar) {
			JButton button = toolBar.add(this);
			button.setToolTipText((String) getValue(TOOL_TIP));
			ImageIcon image = getLargeIcon();

			if(image != null) {
				button.setText("");
				button.setIcon(image);
			} else {
				Border outer = BorderFactory.createEtchedBorder();
				Border inner = BorderFactory.createEmptyBorder(4, 4, 4, 4);
				button.setBorder
						(BorderFactory.createCompoundBorder(outer, inner));
				Integer mnemonic =
						(Integer) getValue(DefaultAction.MNEMONIC_KEY);

				if(mnemonic != null) {
					button.setMnemonic(mnemonic.intValue());
				}
			}

			KeyStroke keyStroke = (KeyStroke) getValue(ACCELERATOR_KEY);

			if(keyStroke != null) {
				button.registerKeyboardAction(this, keyStroke,
						JComponent.WHEN_IN_FOCUSED_WINDOW);
			}

			return button;
		}


		/**
		 *  Messy: Pass on action events to my listeners.
		 *
		 * @param  event  Description of Parameter
		 */

		public void actionPerformed(ActionEvent event) {
			if(listenerList != null) {
				Object[] listeners = listenerList.getListenerList();

				ActionEvent e = new ActionEvent(event.getSource(),
						event.getID(),
						(String) getValue(ACTION_COMMAND_KEY));

				for(int i = 0; i <= listeners.length - 2; i += 2) {
					((ActionListener) listeners[i + 1]).actionPerformed(e);
				}
			}
		}


		/**
		 *  Adds a feature to the ActionListener attribute of the DefaultAction object
		 *
		 * @param  listener  The feature to be added to the ActionListener attribute
		 */
		public void addActionListener(ActionListener listener) {
			if(listenerList == null) {
				listenerList = new EventListenerList();
			}

			listenerList.add(ActionListener.class, listener);
		}


		/**
		 *  Description of the Method
		 *
		 * @param  listener  Description of Parameter
		 */
		public void removeActionListener(ActionListener listener) {
			if(listenerList != null) {
				listenerList.remove(ActionListener.class, listener);
			}
		}
	}


	/**
	 *  A bi-state extension of ToggleAction. Used for toggle buttons.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	public class ToggleAction extends DefaultAction {
		private JCheckBoxMenuItem menuItem = null;
		private JToggleButton button = null;


		/**
		 *  Constructor for the ToggleAction object
		 *
		 * @param  name  Description of Parameter
		 */
		public ToggleAction(String name) {
			super(name);
		}


		/**
		 *  Get the state for the action.
		 *
		 * @return    true if the action's toggle button is selected or the action's
		 *      check box menu item is selected, false otherwise.
		 */

		public boolean getState() {
			if(menuItem != null) {
				return menuItem.getState();
			} else if(button != null) {
				return button.isSelected();
			} else {
				return false;
			}
		}


		/**
		 *  Construct a check box menu item for this action and add it to the menu.
		 *
		 * @param  menu  the menu to which the new menu item is added.
		 * @return       the new menu item.
		 */

		public JMenuItem menuItemFactory(JMenu menu) {
			menuItem = new JCheckBoxMenuItem((String) getValue(Action.NAME));

			menuItem.setActionCommand
					((String) getValue(DefaultAction.ACTION_COMMAND_KEY));
			menuItem.setAccelerator
					((KeyStroke) getValue(ACCELERATOR_KEY));
			menuItem.setState(true);
			menu.add(menuItem);
			menuItem.addActionListener(this);

			return menuItem;
		}
	}


	/**
	 *  DefaultAction for an "Ok" button.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class OkAction extends ActionFactory.DefaultAction {
		/**
		 *  Constructor for the OkAction object
		 */
		public OkAction() {
			super("Ok");
			putValue(Action.NAME, "Ok");
			putValue(DefaultAction.ACTION_COMMAND_KEY, "ok");
		}
	}


	/**
	 *  DefaultAction for a "Cancel" button.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class CancelAction extends ActionFactory.DefaultAction {
		/**
		 *  Constructor for the CancelAction object
		 */
		public CancelAction() {
			super("Cancel");
			putValue(Action.NAME, "Cancel");
			putValue(DefaultAction.ACTION_COMMAND_KEY, "cancel");
			putValue(DefaultAction.ACCELERATOR_KEY,
					KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
		}
	}



	/**
	 *  DefaultAction for a "Create New" button.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class CreateNewAction extends ActionFactory.DefaultAction {
		/**
		 *  Constructor for the CreateNewAction object
		 */
		public CreateNewAction() {
			super("Create New");
			putValue(Action.NAME, "Create New");
			putValue(DefaultAction.ACTION_COMMAND_KEY, "new");
			putValue(DefaultAction.ACCELERATOR_KEY,
					KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
		}
	}


	/**
	 *  DefaultAction for a "Dismiss" button.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class DismissAction extends ActionFactory.DefaultAction {
		/**
		 *  Constructor for the DismissAction object
		 */
		public DismissAction() {
			super("Dismiss");
			putValue(Action.NAME, "Dismiss");
			putValue(DefaultAction.ACTION_COMMAND_KEY, "dismiss");
		}
	}


	/**
	 *  DefaultAction for a "Clear" button or toolbar button.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class ClearAction extends ActionFactory.DefaultAction {
		/**
		 *  Constructor for the ClearAction object
		 */
		public ClearAction() {
			super("Clear");
			putValue(Action.NAME, "Clear");
			putValue(DefaultAction.ACTION_COMMAND_KEY, "clear");
			putValue(DefaultAction.ACCELERATOR_KEY,
					KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0));
		}
	}
}

