/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatParticipant.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmi;
import com.cybertivity.si.server.ChatParticipantCandidate;
import com.cybertivity.si.server.Conversation;
import com.cybertivity.si.server.SI;
import com.cybertivity.si.server.dbaccess.ChatParticipantDomain;
import com.cybertivity.si.server.dbaccess.ChatParticipantPersistentObject;
import com.cybertivity.si.server.dbaccess.ConversationDomain;
import com.cybertivity.si.server.dbaccess.ConversationPersistentObject;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.DialogInterface;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 26, 2001
 */
public class ChatParticipant extends UnicastRemoteObject implements ChatParticipantInterface, Observer {

	private ChatParticipantPersistentObject cppo = null;
	private ChatParticipantCandidate chatParticipant = null;
	private HashMap myConversations = new HashMap(5);


	public ChatParticipant(ChatParticipantCandidate candidate)
		throws RemoteException, SIDatabaseException {
		Integer id = candidate.getId();
		Boolean isSi = candidate.isSi();
		//get chatParticipantPersistantObject
		cppo = findChatParticipantPersistantObject(id, isSi);
		if(cppo == null) {
			cppo = createChatParticipantPersistantObject(id, isSi);
		}
		if(cppo == null) {
			throw new SIDatabaseException("Could not create new Chat Participant!");
		}
		chatParticipant = candidate;
	}


	public long getServerGMTTime()
		throws RemoteException {
		Date now = new Date();
		return now.getTime();
	}


	public String getUserName()
		throws RemoteException {
		return chatParticipant.getUserName();
	}


	public String getMixedCaseName()
		throws RemoteException {
		return chatParticipant.getMixedCaseName();
	}


	public boolean isSi()
		throws RemoteException {
		return chatParticipant.isSi().booleanValue();
	}


	public Integer getId()
		throws RemoteException {
		return cppo.getId();
	}


	public int startNewConversation()
		throws RemoteException, SIDatabaseException {
		Conversation savedConversation = null;
		try {
			ConversationPersistentObject po = new ConversationPersistentObject();
			po.setInitiator(cppo.getId());
			ConversationDomain domain = new ConversationDomain();
			ConversationPersistentObject savedPO = (ConversationPersistentObject)
					domain.save(po);
			savedConversation = new Conversation(savedPO.getId().intValue(), savedPO.getInitiator().intValue(), savedPO.getCreated());
			this.observeConversation(savedConversation);
		} catch(DuplicateRowException e) {
			throw new SIDatabaseException(e.getMessage());
		} catch(MissingAttributeException e) {
			throw new SIDatabaseException(e.getMessage());
		} catch(ObjectHasChangedException e) {
			throw new SIDatabaseException(e.getMessage());
		}
		return savedConversation.getId();
	}


	public void observeConversation(Conversation c)
		throws RemoteException {
		//see if I am already observing it
		if (!this.isObserving(c)) {
			c.addObserver(this);
			myConversations.put(new Integer(c.getId()), c);
			//System.out.println("chatParticipant " + cppo.getId() + ": Added; Conversation " + c.getId() + " now has " + c.countObservers() + " observers");
		}

	}

	/**
	 * Returns true if we are observing this conversation
	 */
	public boolean isObserving(Conversation c){
		Integer id = new Integer (c.getId());
		return myConversations.keySet().contains(id);
	}

	public void observeConversation(int id)throws RemoteException {
		Conversation c = Conversation.getConversation(id);
		if (c!=null) {
			observeConversation(c);
		}else{
			System.out.println("ERROR: ChatParticipant:observeConversation(in i) received a null Conversation to observe! ");
		}
	}


	public void update(Observable o, Object arg) {
		//a statement has been added to the conversation
		Conversation c = (Conversation) o;
		Dialog latestDialog = (Dialog)arg;
		try {
			//ignore it if it is something I said
			if (this.getId().intValue() != latestDialog.getSpeakerId().intValue() ) {
				//only respond if we are si
				if (this.isSi()) {
					//parse and analyze it
					Conversation conversation = (Conversation) o;
					//temp code
					Dialog newDialog = createDialog(this, conversation.getId(), "SI should reply here.");
					conversation.addDialog(newDialog);
				}
			}
		}
		catch (RemoteException ex) {
			System.out.println("ChatParticipant: RemoteException: " + ex.getMessage());
		}
	}


	public DialogInterface speakToChatParticipant(
			ChatParticipantInterface chatParticipantSpokenTo,
			int conversationId,
			String dialog)
		throws RemoteException {
		Dialog newDialog = null;
		Conversation conversation = (Conversation) myConversations.get(new Integer(conversationId));
		if (conversation!=null) {
			chatParticipantSpokenTo.observeConversation(conversationId);
			newDialog = createDialog(this, conversationId, dialog);
			if(newDialog != null) {
				conversation.addDialog(newDialog);
			}
		}
		return newDialog;
	}


	private Dialog createDialog(
			ChatParticipantInterface speaker,
			int conversationId,
			String dialog)
		throws RemoteException {
		Dialog newDialog = null;
		try {
			newDialog = new Dialog(speaker, conversationId, dialog);
		} catch(SIDatabaseException ex) {
			System.out.println("SIDatabaseException: " + ex.getMessage());
		}
		return newDialog;
	}


	private ChatParticipantPersistentObject findChatParticipantPersistantObject(Integer id, Boolean isSi)
		throws RemoteException, SIDatabaseException {
		ChatParticipantPersistentObject cppo = null;
		ChatParticipantDomain cpd = new ChatParticipantDomain();
		return cpd.findbyReferenceAndSIType(id, isSi.booleanValue());
	}


	private ChatParticipantPersistentObject createChatParticipantPersistantObject(Integer id, Boolean isSi)
		throws RemoteException, SIDatabaseException {
		ChatParticipantPersistentObject cppo = null;
		ChatParticipantDomain cpd = new ChatParticipantDomain();
		cppo.setReferenceId(id);
		cppo.setIsSi(isSi);
		try {
			cppo = (ChatParticipantPersistentObject) cpd.save(cppo);
		} catch(DuplicateRowException ex) {
			throw new SIDatabaseException(ex.getMessage());
		} catch(MissingAttributeException ex) {
			throw new SIDatabaseException(ex.getMessage());
		} catch(ObjectHasChangedException ex) {
			throw new SIDatabaseException(ex.getMessage());
		}
		return cppo;
	}
}
