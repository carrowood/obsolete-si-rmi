/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatModel.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Model;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.DialogInterface;
import java.rmi.RemoteException;
import java.rmi.RemoteException;
import java.util.HashMap;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 28, 2001
 */
public class ChatModel extends Model {

	private boolean dateVisible = true;
	private int conversationId = 0;
	private HashMap dialogEntries = new HashMap();


	public ChatModel(int conversationIdArg) {
		conversationId = conversationIdArg;
	}


	public void setDateVisible(boolean dateVisible) {
		this.dateVisible = dateVisible;
	}


	public int getConversationId() {
		return conversationId;
	}


	public boolean isDateVisible() {
		return this.dateVisible;
	}


	public void addDialog(DialogInterface dialog) {
		try {
			dialogEntries.put(dialog.getId(), dialog);
			fireEvent("statementAdded", dialog);
		} catch(RemoteException ex) {
			fireEvent("Disconnected", null);
		}
	}

}
