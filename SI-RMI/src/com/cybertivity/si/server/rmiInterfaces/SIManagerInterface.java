/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SIManagerInterface.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmiInterfaces;
import com.cybertivity.si.server.NoSuchSIException;
import com.cybertivity.si.server.NoSuchUserException;
import com.cybertivity.si.server.dbaccess.UserPersistentObject;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *  Description of the Interface
 *
 * @author     arrowood
 * @created    June 2, 2001
 */
public interface SIManagerInterface extends Remote {

	public void create(UserInterface currentUser,
			String firstName, String middleName, String lastName)
		throws RemoteException, DuplicateRowException, MissingAttributeException,
			ObjectHasChangedException;
}
