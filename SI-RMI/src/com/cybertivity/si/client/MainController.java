/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: MainController.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Controller;
import com.cybertivity.si.client.framework.Dialogs;
import com.cybertivity.si.client.framework.ExceptionDialog;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.ViewEvent;
import com.cybertivity.si.server.*;
import com.cybertivity.si.server.rmi.UserManager;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import com.cybertivity.si.server.rmiInterfaces.UserManagerInterface;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 *  The main part of the program where it all starts
 *
 * @author     carrowood
 * @created    May 21, 2001
 */
public final class MainController extends Controller {

	private MainView mainView = null;
	private LoginView loginView = null;
	private NewUserView newUserView = null;
	private NewUserController newUserController = null;
	private NewSIView newSIView = null;
	private NewSIController newSIController = null;
	private UserInterface currentUser = null;
	//***********  BAD **************
	// THIS SHOULD NOT BE HARD CODED!
	// I guess its not that bad since this isnt for distribution...
	public final static String SERVER = "cybertivity.myip.org";
	//public final static String SERVER = "localhost";


	/*
	 *  Constructor for the MainController object.
	 */
	public MainController() {
		mainView = new MainView();
		mainView.addObserver(this);
		loginView = LoginView.getInstance(mainView, true);
		loginView.addObserver(this);
		loginView.setVisible(true);
	}


	/*
	 *  An event form one of the views OR controllers...
	 */
	public void handleViewEvent(ViewEvent event) {
		Object initiator = event.getInitiator();
		String action = event.getField();
		try {
			if(initiator instanceof MainView) {
				handleMainEvent(event);
			} else if(initiator instanceof LoginView) {
				handleLoginEvent(event);
			} else if(initiator instanceof NewUserView) {
				handleNewUserEvent(event);
			} else if(initiator instanceof NewSIView) {
				handleNewSIEvent(event);
			} else if(initiator instanceof Controller) {
				handleControllerEvents(event);
			} else if(action.equals("easterEgg")) {
				doEasterEgg();
			} else if(action.equals("Disconnected")) {
				handleDisconnectedEvent();
			} else {
				System.err.println("Event not handled: " + event);
			}
		} catch(Exception ex) {
			new ExceptionDialog(ex);
		}

	}


	/*
	 *  Some model event occurred. Respond.
	 */
	public void handleModelEvent(ModelEvent event) {
		//Object initiator = event.getInitiator();
	}


	/*
	 *  Handle an event in the main view window.
	 */
	private void handleMainEvent(ViewEvent event) {
		String action = event.getField();
		Object arg = event.getValue();
		if(action.equals("quit")) {
			System.exit(0);
		} else if(action.equals("newSI")) {
			try {
				newSIView = new NewSIView(mainView, true);
				newSIController = NewSIController.getInstance(currentUser);
				newSIController.addObserver(this);
				newSIView.addObserver(newSIController);
				newSIView.addObserver(this);
				newSIView.setVisible(true);
			} catch(RemoteException e) {
				Dialogs.showError("Connection Problems", "Problems were "
						 + "encountered while trying to contact the server.  Please  "
						 + "log out and try again.");
				mainView.setVisible(true);
			}
		} else if(action.equals("logoff")) {
			logoff();
		} else if(action.equals("NewChatWindow")) {
			makeNewChatWindow((ChatParticipantInterface) arg);
		} else {
			throw new java.lang.UnsupportedOperationException("Error: MainController recieved an action that has not been implemented. ACTION:" + action);
		}
	}


	private void doEasterEgg() {
		Dialogs.showInformation("Credits", "Credits: Written and designed by Chris Arrowood.\n\nSorry for such a lame easter egg, but my time has been consumed with more important parts of this application.  \n\n:-)");
	}


	private void makeNewChatWindow(ChatParticipantInterface cp) {
		ChatController chatController = new ChatController(currentUser);
		chatController.addObserver(this);
		ChatView chatView = ChatView.getChatView(mainView, false, cp);
		chatView.addObserver(chatController);
		chatView.setVisible(true);
	}


	private void logoff() {
		currentUser = null;
		mainView.setVisible(false);
		loginView = LoginView.getInstance(mainView, true);
		loginView.setEnabled(true);
		loginView.setVisible(true);
	}


	private void handleLoginEvent(ViewEvent event) {
		String action = event.getField();
		LoginView loginView = (LoginView) event.getInitiator();
		if(action.equals("ok")) {
			String userName = loginView.getUserName();
			String password = loginView.getPassword();
			loginView.setEnabled(false);
			authenticate(userName, password);
		} else if(action.equals("new")) {
			loginView.closeDialog();
			newUserView = new NewUserView(mainView, true);
			newUserController = NewUserController.getInstance();
			newUserController.addObserver(this);
			newUserView.addObserver(newUserController);
			newUserView.addObserver(this);
			newUserView.setVisible(true);
		} else if(action.equals("cancel")) {
			System.exit(0);
		} else if(action.equals("quit")) {
			System.exit(0);
		}
	}


	private void handleNewUserEvent(ViewEvent event) {
		String action = event.getField();
		Object value = event.getValue();
		NewUserView newUserView = (NewUserView) event.getInitiator();
		if(action.equals("cancel")) {
			newUserView.setVisible(false);
			loginView.setVisible(true);
		}
	}


	/*
	 *  This handles all events for all controllers that we observe. I probably
	 *  should break it up into a method for each like the Views but they should
	 *  not be that many of them... for now anyway... ;-)
	 */
	private void handleControllerEvents(ViewEvent event) {
		String action = event.getField();
		String value = (String) event.getValue();
		if(action.equals("UserAdded")) {
			loginView.setUserName((String) value);
			loginView.requestFocusOnPassword();
		} else if(action.equals("RefreshSIList")) {
			mainView.reloadSIList();
		} else if(action.equals("Disconnected")) {
			handleDisconnectedEvent();
		}
	}


	private void handleDisconnectedEvent() {
		Dialogs.showError("Disconnected", "Your connection with the server has been severed.  Please log in and try again.");
		logoff();
	}


	private void handleNewSIEvent(ViewEvent event) {
		String action = event.getField();
		NewSIView newSIView = (NewSIView) event.getInitiator();
		if(action.equals("cancel")) {
			newSIView.setVisible(false);
			mainView.setVisible(true);
		}
	}


	/**
	 *  Sends a message to the view to set to preferred size and set visible.
	 */
	private void pack() {
		mainView.pack();
	}


	private void authenticate(String username, String password) {
		boolean isAuthenticated = false;
		boolean exceptionCaught = false;
		//do rmi auth here
		try {
			UserManagerInterface userManager = (UserManagerInterface)
					Naming.lookup("rmi://" + SERVER + "/" + UserManager.JNI_NAME);
			UserInterface user = userManager.getByUserName(username);
			isAuthenticated = user.authenticate(password);
			currentUser = user;
		} catch(NoSuchUserException e) {
			//System.err.println("Caught NoSuchUserException Error: " + e.getMessage());
		} catch(RemoteException e) {
			exceptionCaught = true;
			System.err.println("Caught RemoteException Error: " + e.getMessage());
		} catch(MalformedURLException e) {
			exceptionCaught = true;
			System.err.println("Caught MalformedURLException Error: " + e.getMessage());
		} catch(NotBoundException e) {
			exceptionCaught = true;
			System.err.println("Caught NotBoundException Error: " + e.getMessage());
		}
		if(isAuthenticated) {
			loginView.setVisible(false);
			loginView.closeDialog();
			mainView.setCurrentUser(currentUser);
			mainView.setVisible(true);
		} else if(!exceptionCaught) {
			String msg = "Authentication failed.  Please" +
					" check your username and password and try again.";
			Dialogs.showWarning("Login Failure", msg);
			loginView.setPassword("");
			loginView.setEnabled(true);
		} else {
			loginView.setEnabled(true);
		}
	}


	public static void main(String args[]) {
		//Splash splash = new Splash (do graphic and put path here);
		MainController controller = new MainController();
		controller.pack();
		//splash.dispose();
	}

}
