/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatParticipantCandidate.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.rmi.ChatParticipant;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;

import java.rmi.RemoteException;

/**
 *  Description of the Interface
 *
 * @author     arrowood
 * @created    July 5, 2001
 */
public interface ChatParticipantCandidate {

	public Integer getId()
		throws RemoteException;


	public String getMixedCaseName();


	public Boolean isSi();


	public String getUserName()
		throws RemoteException;

}
