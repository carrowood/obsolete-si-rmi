/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserManager.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmi;
import com.cybertivity.si.server.NoSuchUserException;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.dbaccess.ChatParticipantDomain;
import com.cybertivity.si.server.dbaccess.ChatParticipantPersistentObject;
import com.cybertivity.si.server.dbaccess.UserDomain;
import com.cybertivity.si.server.dbaccess.UserPersistentObject;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import com.cybertivity.si.server.rmiInterfaces.UserManagerInterface;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

/**
 *  Manages the User class.
 *
 * @author     carrowood
 * @created    May 21, 2001
 */
public class UserManager extends UnicastRemoteObject implements UserManagerInterface {

	public final static String JNI_NAME = "userManager";


	public UserManager()
		throws RemoteException {
	}


	public UserInterface getByUserName(String username)
		throws RemoteException, NoSuchUserException {
		User userToReturn = null;
		UserPersistentObject found = getPersistentObjectByUsername(username);
		if(found == null) {
			throw new NoSuchUserException("The specified user does not exist in the database.");
		} else {
			userToReturn = new User(found);
		}
		return userToReturn;
	}


	public UserInterface create(String username, String password, String firstName, String
			lastName)
		throws RemoteException, DuplicateRowException,
			MissingAttributeException, ObjectHasChangedException {
		UserPersistentObject userPO = new UserPersistentObject();
		userPO.setUsername(username);
		userPO.setPassword(password);
		userPO.setFirstName(firstName);
		userPO.setLastName(lastName);
		UserDomain domain = new UserDomain();
		UserPersistentObject savedUserPO = (UserPersistentObject)
				domain.save(userPO);
		Integer chatParticipantId = createChatParticipant(savedUserPO);
		//set chatParticipantId
		//savedUserPO.setChatParticipantId(chatParticipantId);
		//domain.save(savedUserPO);
		return new User(savedUserPO);
	}

	private Integer createChatParticipant(UserPersistentObject newUserPO)
		throws RemoteException, DuplicateRowException,
			MissingAttributeException, ObjectHasChangedException {
		ChatParticipantPersistentObject po = new ChatParticipantPersistentObject();
		po.setReferenceId(newUserPO.getId());
		po.setIsSi(new Boolean(false));
		ChatParticipantPersistentObject savedPO =
				(ChatParticipantPersistentObject) new ChatParticipantDomain().save(po);
		return savedPO.getId();
	}
	public static boolean exists(String username) {
		boolean exists = false;
		UserPersistentObject found = getPersistentObjectByUsername(username);
		if(found != null) {
			exists = true;
		}
		return exists;
	}


	private static UserPersistentObject getPersistentObjectByUsername(String username) {
		UserPersistentObject persistentObject = new UserPersistentObject();
		try {
			persistentObject = new UserDomain().findForUserName(username);
		} catch(NoSuchUserException e) {
			persistentObject = null;
		} catch(SIDatabaseException e) {
			persistentObject = null;
			e.printStackTrace();//should never happen
		}

		return persistentObject;
	}
}
