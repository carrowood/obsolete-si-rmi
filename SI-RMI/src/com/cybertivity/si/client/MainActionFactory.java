/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: MainActionFactory.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.ActionFactory;
import java.awt.Event;
import javax.swing.Action;
import javax.swing.KeyStroke;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 2, 2001
 */
public class MainActionFactory extends ActionFactory {
	public MainActionFactory(String path) {
		super(path);
	}


	public DefaultAction createAction(String command) {
		DefaultAction action = super.createAction(command);

		if(command.equals("newSI")) {
			action = new NewSIAction();
		}
		if(command.equals("quit")) {
			action = new QuitAction();
		} else if(command.equals("cancel")) {
			action = new CancelAction();
		} else if(command.equals("about")) {
			action = new AboutAction();
		} else if(command.equals("logoff")) {
			action = new LogoffAction();
		}
		return action;
	}


	private class NewSIAction extends ActionFactory.DefaultAction {
		public NewSIAction() {
			super("NewSI");
			putValue(Action.NAME, "New");
			//putValue (Action.SMALL_ICON, getIcon ("New16.gif"));
			//putValue (DefaultAction.LARGE_ICON, getIcon ("New24.gif"));
			putValue(DefaultAction.TOOL_TIP, "New SI Personality");
			putValue(DefaultAction.MNEMONIC_KEY, new Integer('N'));
			putValue(DefaultAction.ACTION_COMMAND_KEY, "newSI");
			putValue(DefaultAction.ACCELERATOR_KEY,
					KeyStroke.getKeyStroke('N', Event.CTRL_MASK, false));
		}
	}



	private class QuitAction extends DefaultAction {
		public QuitAction() {
			super("Quit");
			putValue(Action.NAME, "Quit");
			putValue(Action.SMALL_ICON, null);
			putValue(LARGE_ICON, null);
			putValue(TOOL_TIP, "Quit application");
			putValue(ACTION_COMMAND_KEY, "quit");
			putValue(ACCELERATOR_KEY,
					KeyStroke.getKeyStroke('Q', Event.CTRL_MASK, false));
		}
	}


	private class LogoffAction extends DefaultAction {
		public LogoffAction() {
			super("Logoff");
			putValue(Action.NAME, "Logoff");
			putValue(Action.SMALL_ICON, null);
			putValue(LARGE_ICON, null);
			putValue(TOOL_TIP, "Logoff application");
			putValue(ACTION_COMMAND_KEY, "logoff");
			putValue(ACCELERATOR_KEY,
					KeyStroke.getKeyStroke('L', Event.CTRL_MASK, false));
		}
	}



	private class CancelAction extends DefaultAction {
		public CancelAction() {
			super("Cancel");
			putValue(Action.NAME, "Cancel");
			//putValue(Action.SMALL_ICON, getIcon("Stop16.gif"));
			//putValue(LARGE_ICON, getIcon("Stop24.gif"));
			putValue(TOOL_TIP, "Cancel query");
			putValue(ACTION_COMMAND_KEY, "cancel");
			putValue(ACCELERATOR_KEY, null);
		}
	}


	private class AboutAction extends DefaultAction {
		public AboutAction() {
			super("About");
			putValue(Action.NAME, "About...");
			putValue(Action.SMALL_ICON, null);
			putValue(LARGE_ICON, null);
			putValue(TOOL_TIP, "About SI");
			putValue(ACTION_COMMAND_KEY, "about");
			putValue(ACCELERATOR_KEY, null);
		}
	}

}

