/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: NewSIController.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Controller;
import com.cybertivity.si.client.framework.Dialogs;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.ViewEvent;
import com.cybertivity.si.server.dbaccess.SIDomain;
import com.cybertivity.si.server.dbaccess.SIPersistentObject;
import com.cybertivity.si.server.rmi.SIManager;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import com.cybertivity.si.util.TextLib;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 3, 2001
 */
public class NewSIController extends Controller {
	private UserInterface currentUser = null;

	private static NewSIController instance = null;


	private NewSIController(UserInterface currentUserArg)
		throws RemoteException {
		currentUser = currentUserArg;
	}


	public void handleModelEvent(ModelEvent event) {

	}


	public void handleViewEvent(ViewEvent event) {
		String action = event.getField();
		NewSIView newSIView = (NewSIView) event.getInitiator();
		if(action.equals("cancel")) {
			//let MainController handle it
		} else if(action.equals("ok")) {
			try {
				createSI(newSIView);
			} catch(NewSIException e) {
				Dialogs.showWarning("Could Not Create New SI Personality", e.getMessage());
			}
		}
	}


	public void addSIToDatabase(String firstName, String middleName,
			String lastName)
		throws NewSIException {
		boolean success = true;
		String errMessage = "";

		try {
			SIManager manager = new SIManager();
			manager.create(currentUser, firstName, middleName, lastName);
		} catch(RemoteException re) {
			success = false;
			fireEvent("Disconnected", null);
		} catch(DuplicateRowException dre) {
			success = false;
			errMessage = "Error: Id exists!";
		} catch(MissingAttributeException e) {
			success = false;
			errMessage = "NewSIController: MissingAttributeException encountered: " + e.getMessage();
		} catch(ObjectHasChangedException e) {
			success = false;
			errMessage = "NewSIController: ObjectHasChangedException encountered: " + e.getMessage();
		}

		if(!success) {
			throw new NewSIException(errMessage);
		}
	}


	private void createSI(NewSIView newSIView)
		throws NewSIException {
		try {
			checkForValidFirstName(newSIView.getFirstName());
			checkForValidMiddleName(newSIView.getMiddleName());

			addSIToDatabase(newSIView.getFirstName(),
					newSIView.getMiddleName(), currentUser.getLastName());
			Dialogs.showInformation("SI Created", "A new SI personality has "
					 + "successfully been created.");
			newSIView.setVisible(false);
			fireEvent("RefreshSIList", "");
		} catch(RemoteException ex) {
			fireEvent("Disconnected", null);
		}

	}


	/**
	 *  Singleton
	 *
	 * @param  currentUser          Description of Parameter
	 * @return                      The Instance value
	 * @exception  RemoteException  Description of Exception
	 */
	public static NewSIController getInstance(UserInterface currentUser)
		throws RemoteException {
		if(instance == null) {
			instance = new NewSIController(currentUser);
		}
		return instance;
	}


	public static void checkForValidFirstName(String fn)
		throws NewSIException {
		String errMessage = "The first name field is not valid.";
		if(!TextLib.validateString(fn, false, 25, 2)) {
			throw new NewSIException(errMessage);
		}
	}


	public static void checkForValidMiddleName(String ln)
		throws NewSIException {
		String errMessage = "The middle name field is not valid.";
		if(!TextLib.validateString(ln, true, 25, 2)) {
			throw new NewSIException(errMessage);
		}
	}

}
