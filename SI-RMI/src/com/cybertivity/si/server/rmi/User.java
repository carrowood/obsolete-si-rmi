/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: User.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmi;
import com.cybertivity.si.server.ChatParticipantCandidate;
import com.cybertivity.si.server.SI;
import com.cybertivity.si.server.dbaccess.ConversationDomain;
import com.cybertivity.si.server.dbaccess.ConversationPersistentObject;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.dbaccess.SIDomain;
import com.cybertivity.si.server.dbaccess.SIPersistentObject;
import com.cybertivity.si.server.dbaccess.UserPersistentObject;
import com.cybertivity.si.server.dbaccess.UserToSIResolutionDomain;
import com.cybertivity.si.server.dbaccess.UserToSiResolutionPersistentObject;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Observable;

/**
 *  Description of the Class
 *
 * @author     carrowood
 * @created    May 19, 2001
 */
public class User extends UnicastRemoteObject implements UserInterface, ChatParticipantCandidate {

	private UserPersistentObject userPersistentObject = null;


	public User(UserPersistentObject upo)
		throws RemoteException {
		userPersistentObject = upo;
	}


	public void setUserPersistentObject(UserPersistentObject upo) {
		upo = userPersistentObject;
	}


	public String getUserName()
		throws RemoteException {
		return userPersistentObject.getUsername();
	}


	public Boolean isSi() {
		return new Boolean(false);
	}


	public List getAllowedSIsAsChatParticipants()
		throws RemoteException {
		//get a list of SIPersonality ID's that we have access to
		List returnList = new ArrayList();
		List SIidList = new UserToSIResolutionDomain().findForUserID(userPersistentObject.getId().intValue());
		if(SIidList != null) {
			for(int i = 0; i < SIidList.size(); i++) {
				UserToSiResolutionPersistentObject obj =
						(UserToSiResolutionPersistentObject) SIidList.get(i);
				//for each one get the SIPO
				SIPersistentObject sipo = (SIPersistentObject) new SIDomain().find(obj.getId());
				//now create an ChatParticipant and add to return list
				SI si = SI.getInstance(sipo);
				if(si != null) {
					try {
						ChatParticipant newChatParticipant = new ChatParticipant(si);
						returnList.add(newChatParticipant);
					} catch(SIDatabaseException ex) {
						ex.printStackTrace();
					}
				}
			}
		}
		return returnList;
	}


	public String getMixedCaseName() {
		return userPersistentObject.getFirstName() + " "
		//+ userPersistentObject.getMiddleName().substring(0, 1).toUpperCase() + " "
				 + userPersistentObject.getLastName();
	}


	public String getLastName()
		throws RemoteException {
		return userPersistentObject.getLastName();
	}


	public Integer getId()
		throws RemoteException {
		return userPersistentObject.getId();
	}


	public ChatParticipantInterface becomeChatParticipant()
		throws RemoteException, SIDatabaseException {
		return new ChatParticipant(this);
	}


	public boolean authenticate(String password)
		throws RemoteException {
		boolean isValid = false;
		if(userPersistentObject.getPassword().equals(password)) {
			isValid = true;
		}
		return isValid;
	}

}
