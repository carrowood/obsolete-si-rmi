/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatController.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Controller;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.ViewEvent;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.rmi.ChatParticipant;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.DialogInterface;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import java.rmi.RemoteException;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 21, 2001
 */
public class ChatController extends Controller {

	private ChatParticipantInterface currentUser;
	private ChatModel chatModel = null;


	public ChatController(UserInterface currentUserArg) {
		try {
			currentUser = currentUserArg.becomeChatParticipant();
		} catch(RemoteException ex) {
			System.out.println("RemoteException: " + ex.getMessage());
			ex.printStackTrace();
			fireEvent("Disconnected", null);
		} catch(SIDatabaseException ex) {
			fireEvent("Disconnected", null);
		}
	}


	public void handleModelEvent(ModelEvent event) {

	}


	public void handleViewEvent(ViewEvent event) {
		String action = event.getField();
		ChatView chatView = (ChatView) event.getInitiator();
		if(action.equals("cancel")) {
			chatView.closeDialog();
		} else if(action.equals("textEntered")) {
			handleTextEntered(chatView);
		} else if(action.equals("quit")) {
			chatView.closeDialog();
		} else if(action.equals("Disconnected")) {
			fireEvent("Disconnected", null);
		} else if(action.equals("easterEgg")) {
			fireEvent("easterEgg",null);
		}
	}


	private void initializeChatModel(ChatView chatView, ChatParticipantInterface chatParticipantSpokenTo)
		throws SIDatabaseException, RemoteException {
		if(chatModel == null) {
			int conversationId = currentUser.startNewConversation();
			chatModel = new ChatModel(conversationId);
			chatModel.addObserver(chatView);
		}
	}


	private void handleTextEntered(ChatView chatView) {
		try {
			ChatParticipantInterface chatParticipantSpokenTo =
					chatView.getChatParticipant();
			initializeChatModel(chatView, chatParticipantSpokenTo);
			DialogInterface dialog = currentUser.speakToChatParticipant(
					chatParticipantSpokenTo,
					chatModel.getConversationId(),
					chatView.getEnteredText());
			if(dialog != null) {
				chatModel.addDialog(dialog);
			}
			chatView.clearTextEntry();
		} catch(RemoteException ex) {
			System.out.println("RemoteException: " + ex.getMessage());
			ex.printStackTrace();
			fireEvent("Disconnected", null);
		} catch(SIDatabaseException ex) {
			fireEvent("Disconnected", null);
		}
	}
}
