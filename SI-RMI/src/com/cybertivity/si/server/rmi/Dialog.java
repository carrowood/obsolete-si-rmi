/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Dialog.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.rmi;
import com.cybertivity.si.server.dbaccess.DialogDomain;
import com.cybertivity.si.server.dbaccess.DialogPersistentObject;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.DialogInterface;
import com.is.jrf.DuplicateRowException;
import com.is.jrf.MissingAttributeException;
import com.is.jrf.ObjectHasChangedException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Timestamp;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 30, 2001
 */
public class Dialog extends UnicastRemoteObject implements DialogInterface {

	private DialogPersistentObject dialogPO = null;
	private String SpeakersName = null;


	public Dialog(ChatParticipantInterface speakerArg, int conversationIdArg,
			String contents)
		throws SIDatabaseException, RemoteException {
		try {
			DialogPersistentObject po = new DialogPersistentObject();
			po.setSpeakersID(speakerArg.getId());
			po.setConversationID(new Integer(conversationIdArg));
			po.setContents(contents);
			DialogDomain domain = new DialogDomain();
			DialogPersistentObject savedDialogPO = (DialogPersistentObject) domain.save(po);
			dialogPO = savedDialogPO;
			SpeakersName = speakerArg.getUserName();
		} catch(RemoteException ex) {
			throw new SIDatabaseException(ex.getMessage());
		} catch(DuplicateRowException ex) {
			throw new SIDatabaseException(ex.getMessage());
		} catch(MissingAttributeException ex) {
			throw new SIDatabaseException(ex.getMessage());
		} catch(ObjectHasChangedException ex) {
			throw new SIDatabaseException(ex.getMessage());
		}
	}


	public Integer getConversationID()  throws RemoteException{
		return dialogPO.getConversationID();
	}


	public String getContents()  throws RemoteException{
		return dialogPO.getContents();
	}


	public long getTimeSpoken()  throws RemoteException{
		return dialogPO.getTimeSpoken().getTime();
	}


	public Integer getId() throws RemoteException{
		return dialogPO.getId();
	}


	public Integer getSpeakerId() throws RemoteException{
		return dialogPO.getSpeakersID();
	}

	public String getSpeakersName() throws RemoteException {
		return this.SpeakersName;
	}

}
