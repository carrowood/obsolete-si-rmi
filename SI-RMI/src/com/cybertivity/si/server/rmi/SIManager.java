/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SIManager.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmi;
import com.cybertivity.si.server.dbaccess.SIDomain;
import com.cybertivity.si.server.dbaccess.SIPersistentObject;
import com.cybertivity.si.server.dbaccess.UserPersistentObject;
import com.cybertivity.si.server.dbaccess.UserToSIResolutionDomain;
import com.cybertivity.si.server.dbaccess.UserToSiResolutionPersistentObject;
import com.cybertivity.si.server.dbaccess.ChatParticipantDomain;
import com.cybertivity.si.server.dbaccess.ChatParticipantPersistentObject;
import com.cybertivity.si.server.rmiInterfaces.SIManagerInterface;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 3, 2001
 */
public class SIManager extends UnicastRemoteObject implements SIManagerInterface {

	public SIManager()
		throws RemoteException {
	}



	public void create(UserInterface currentUser,
			String firstName, String middleName,
			String lastName)
		throws RemoteException, DuplicateRowException,
			MissingAttributeException, ObjectHasChangedException {
		SIPersistentObject po = new SIPersistentObject();
		po.setFirstName(firstName);
		po.setMiddleName(middleName);
		po.setLastName(lastName);
		SIPersistentObject savedPO = null;
		SIDomain domain = new SIDomain();
		savedPO = (SIPersistentObject) domain.save(po);
		addUserToSi(currentUser.getId(), savedPO.getId());
		Integer chatParticipantId = createChatParticipant(savedPO);
	}

	private Integer createChatParticipant(SIPersistentObject newSIPO)
		throws RemoteException, DuplicateRowException,
			MissingAttributeException, ObjectHasChangedException {
		ChatParticipantPersistentObject po = new ChatParticipantPersistentObject();
		po.setReferenceId(newSIPO.getId());
		po.setIsSi(new Boolean(true));
		ChatParticipantPersistentObject savedPO =
				(ChatParticipantPersistentObject) new ChatParticipantDomain().save(po);
		return savedPO.getId();
	}

	/**
	 *  This method sets the permission to allow a user to interact with the
	 *  specified SI Personality
	 *
	 * @param  userId                         The ID of the User
	 * @param  siId                           The feature to be added to the
	 *      UserToSi attribute
	 * @exception  RemoteException            Description of Exception
	 * @exception  DuplicateRowException      Description of Exception
	 * @exception  MissingAttributeException  Description of Exception
	 * @exception  ObjectHasChangedException  Description of Exception
	 */
	public void addUserToSi(Integer userId, Integer siId)
		throws RemoteException, DuplicateRowException,
			MissingAttributeException, ObjectHasChangedException {
		UserToSiResolutionPersistentObject po = new UserToSiResolutionPersistentObject();
		po.setSiId(siId);
		po.setUserId(userId);
		UserToSiResolutionPersistentObject savedPO = null;
		savedPO = (UserToSiResolutionPersistentObject) new UserToSIResolutionDomain().save(po);
	}

}
