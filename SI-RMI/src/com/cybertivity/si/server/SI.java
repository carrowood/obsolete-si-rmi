/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SI.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.dbaccess.SIPersistentObject;
import com.cybertivity.si.server.rmi.ChatParticipant;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.HashMap;
import java.util.Observable;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 3, 2001
 */
public class SI implements ChatParticipantCandidate {

	private SIPersistentObject siPersistentObject = null;
	private static HashMap existingSIs = new HashMap();


	private SI(SIPersistentObject sipo)
		throws RemoteException {
		siPersistentObject = sipo;
		existingSIs.put(sipo.getId(), this);
	}


	public void setPersistentObject(SIPersistentObject sipo) {
		sipo = siPersistentObject;
	}


	public SIPersistentObject getPersistentObject() {
		return siPersistentObject;
	}


	public Integer getId()
		throws RemoteException {
		return siPersistentObject.getId();
	}


	public String getMixedCaseName() {
		return siPersistentObject.getFirstName() + " "
				 + siPersistentObject.getMiddleName().substring(0, 1).toUpperCase() + " "
				 + siPersistentObject.getLastName();
	}


	public Boolean isSi() {
		return new Boolean(true);
	}


	public String getUserName()
		throws RemoteException {
		return "SI-ID-" + siPersistentObject.getId();
	}


	public String acceptChatStatement(String statement)
		throws RemoteException {
		//temp implementation
		return "You said: " + statement;
	}



	public static SI getInstance(SIPersistentObject sipo)
		throws RemoteException {
		Integer sipoID = sipo.getId();
		SI found = (SI) existingSIs.get(sipoID);
		if(found != null) {
			return found;
		} else {
			SI returnSI = new SI(sipo);
			existingSIs.put(sipoID, returnSI);
			return returnSI;
		}
	}
}
