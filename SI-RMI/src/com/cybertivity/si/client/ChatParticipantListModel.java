/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatParticipantListModel.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Model;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Vector;
import javax.swing.ListModel;
import javax.swing.event.ListDataListener;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 2, 2001
 */
public class ChatParticipantListModel extends Model implements ListModel {
	private List chatParticipantList = new ArrayList();
	private UserInterface currentUser = null;
	private HashSet datalisteners = null;


	public ChatParticipantListModel(UserInterface currentUserArg)
		throws RemoteException {
		currentUser = currentUserArg;
		List retrievedList = currentUser.getAllowedSIsAsChatParticipants();
		if(retrievedList != null) {
			chatParticipantList = retrievedList;
		}
	}



	public int getSize() {
		return chatParticipantList.size();
	}


	public Object getElementAt(int index) {
		ChatParticipantInterface temp = (ChatParticipantInterface) chatParticipantList.get(index);
		String returnString = "";
		try {
			returnString = temp.getMixedCaseName();
		} catch(RemoteException ex) {
			returnString = "<ERROR>";
			//fireEvent("disconnected");
		}
		return returnString;
	}


	public ChatParticipantInterface getByIndex(int index)
		throws RemoteException {
		return (ChatParticipantInterface) chatParticipantList.get(index);
	}


	public void addListDataListener(ListDataListener list) {
		if(datalisteners == null) {
			datalisteners = new HashSet();
		}
		datalisteners.add(list);
	}


	public void removeListDataListener(ListDataListener list) {
		if(datalisteners != null) {
			datalisteners.remove(list);
		}
	}

}
