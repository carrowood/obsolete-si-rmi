/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Conversation.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server;

import com.cybertivity.si.server.rmi.ChatParticipant;
import com.cybertivity.si.server.rmi.Dialog;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import java.io.Serializable;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import java.util.HashMap;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 30, 2001
 */
public class Conversation extends Observable {

	private ArrayList dialogEntries = new ArrayList();
	private int id = 0;
	private int initiatorId = 0;
	private Timestamp created = null;
	private static HashMap activeConversations = new HashMap();


	public Conversation(int idArg, int initiatorIdArg, Timestamp createdArg) {
		id = idArg;
		initiatorId = initiatorIdArg;
		created = createdArg;
		activeConversations.put(new Integer(id), this);
	}

	public static Conversation getConversation(int id){
		return (Conversation) activeConversations.get(new Integer(id));
	}

	public int getId() {
		return id;
	}


	public Timestamp getCreated() {
		return created;
	}


	public int getInitiatorId() {
		return initiatorId;
	}


	public boolean addDialog(Dialog statement) {
		//System.out.println("Conversation  " + id + ":  calling notifyObservers() for " + this.countObservers() + " Observers.");
		setChanged();
		notifyObservers(statement);
		boolean returnVar = dialogEntries.add(statement);
		return returnVar;
	}
}
