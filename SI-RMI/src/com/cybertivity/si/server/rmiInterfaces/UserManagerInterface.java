/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserManagerInterface.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmiInterfaces;
import com.cybertivity.si.server.NoSuchUserException;

import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *  Description of the Interface
 *
 * @author     carrowood
 * @created    May 21, 2001
 */
public interface UserManagerInterface extends Remote {

	public UserInterface getByUserName(String username)
		throws RemoteException, NoSuchUserException;


	public UserInterface create(String username, String password,
			String firstName, String lastName)
		throws RemoteException, DuplicateRowException, MissingAttributeException,
			ObjectHasChangedException;
}
