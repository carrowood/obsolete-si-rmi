/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatParticipantInterface.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmiInterfaces;
import com.cybertivity.si.server.Conversation;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.rmi.ChatParticipant;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *  Title: Simulated Intelligence Description: Copyright: Copyright (c) 2001
 *  Company: Cybertivity
 *
 * @author     Chris Arrowood
 * @created    June 26, 2001
 * @version    1.0
 */

public interface ChatParticipantInterface extends Remote {

	public String getMixedCaseName()
		throws RemoteException;


	public String getUserName()
		throws RemoteException;


	public void observeConversation(int conversationId)
		throws RemoteException;


	public long getServerGMTTime()
		throws RemoteException;


	public boolean isSi()
		throws RemoteException;


	public Integer getId()
		throws RemoteException;


	public int startNewConversation()
		throws RemoteException, SIDatabaseException;


	public DialogInterface speakToChatParticipant(
			ChatParticipantInterface chatParticipantSpokenTo,
			int conversationId,
			String dialog)
		throws RemoteException;

}
