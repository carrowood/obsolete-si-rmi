/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: NewUserController.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Controller;
import com.cybertivity.si.client.framework.Dialogs;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.ViewEvent;
import com.cybertivity.si.server.rmi.UserManager;
import com.cybertivity.si.util.TextLib;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;
import java.sql.SQLException;

/**
 *  Controller for the "NewUserView". Used when one creates a new user.
 *
 * @author     carrowood
 * @created    May 22, 2001
 */
public class NewUserController extends Controller {

	private static NewUserController instance = null;


	private NewUserController() {
	}


	public void handleViewEvent(ViewEvent event) {
		String action = event.getField();
		NewUserView newUserView = (NewUserView) event.getInitiator();
		if(action.equals("cancel")) {
			//let MainController handle it
		} else if(action.equals("ok")) {
			newUserView.setVisible(false);
			try {
				createUser(newUserView);
			} catch(NewUserException nue) {
				Dialogs.showWarning("Could Not Create New Acount", nue.getMessage());
				newUserView.setVisible(true);
			}
		}
	}


	public void createUser(NewUserView newUserView)
		throws NewUserException {
		checkForValidUserName(newUserView.getUserName());
		checkForMatchingPasswords(newUserView.getPassword(), newUserView.getPasswordVerify());
		checkForValidPasswords(newUserView.getPassword());
		checkForValidFirstName(newUserView.getFirstName());
		checkForValidLastName(newUserView.getLastName());
		checkForExistingUserName(newUserView.getUserName());
		addUserToDatabase(newUserView.getUserName(), newUserView.getPassword(),
				newUserView.getFirstName(), newUserView.getLastName());
		Dialogs.showInformation("Account Created", "Your account has successfully "
				 + "been created.");
		fireEvent("UserAdded", newUserView.getUserName());
		newUserView.close();
	}


	public void addUserToDatabase(String username, String password,
			String firstName, String lastName)
		throws NewUserException {
		boolean success = true;
		String errMessage = "";
		try {
			UserManager userMgr = new UserManager();
			userMgr.create(username, password, firstName, lastName);
		} catch(RemoteException re) {
			success = false;
			errMessage = "Server could not be reached! ";
			System.err.println("Error: " + re.getMessage());
		} catch(DuplicateRowException dre) {
			success = false;
			errMessage = "Error: Username exists!";
		} catch(MissingAttributeException e) {
			success = false;
			errMessage = "NewUserController: MissingAttributeException encountered: " + e.getMessage();
		} catch(ObjectHasChangedException e) {
			success = false;
			errMessage = "NewUserController: ObjectHasChangedException encountered: " + e.getMessage();
		}
		if(!success) {
			System.err.println(errMessage);
			throw new NewUserException(errMessage);
		}
	}


	public void handleModelEvent(ModelEvent event) {

	}


	/**
	 *  Singleton
	 *
	 * @return    The Instance value
	 */
	public static NewUserController getInstance() {
		if(instance == null) {
			instance = new NewUserController();
		}
		return instance;
	}


	public static void checkForValidUserName(String userName)
		throws NewUserException {
		String errMessage = "The username you have chosen is invalid.";
		if(!TextLib.validateString(userName, false, 25, 6)) {
			throw new NewUserException(errMessage);
		}
	}


	public static void checkForMatchingPasswords(String pw1, String pw2)
		throws NewUserException {
		String errMessage = "The passwords don't match.";
		if(!(pw1.equals(pw2))) {
			throw new NewUserException(errMessage);
		}
	}


	public static void checkForValidPasswords(String pw)
		throws NewUserException {
		String errMessage = "The password is not valid.";
		if(!TextLib.validateString(pw, false, 25, 6)) {
			throw new NewUserException(errMessage);
		}
	}


	public static void checkForValidFirstName(String fn)
		throws NewUserException {
		String errMessage = "The first name field is not valid.";
		if(!TextLib.validateString(fn, false, 25, 2)) {
			throw new NewUserException(errMessage);
		}
	}


	public static void checkForValidLastName(String ln)
		throws NewUserException {
		String errMessage = "The last name field is not valid.";
		if(!TextLib.validateString(ln, false, 25, 2)) {
			throw new NewUserException(errMessage);
		}
	}


	public static void checkForExistingUserName(String username)
		throws NewUserException {
		String errMessage = "The username you have choosen is already in use.";
		if(UserManager.exists(username)) {
			throw new NewUserException(errMessage);
		}
	}

}
