/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserInterface.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmiInterfaces;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.dbaccess.UserPersistentObject;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 *  Description of the Interface
 *
 * @author     carrowood
 * @created    May 21, 2001
 */
public interface UserInterface extends Remote {

	public boolean authenticate(String password)
		throws RemoteException;


	public ChatParticipantInterface becomeChatParticipant()
		throws RemoteException,SIDatabaseException;


	public Integer getId()
		throws RemoteException;


	public String getLastName()
		throws RemoteException;


	/**
	 *  Returns a List of SI's that this user has access to
	 *
	 * @return                      The AllowedSIsAsChatParticipants value
	 * @exception  RemoteException  Description of Exception
	 */
	public List getAllowedSIsAsChatParticipants()
		throws RemoteException;

}
