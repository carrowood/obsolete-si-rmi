/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: DialogPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;
import java.sql.Timestamp;

/**
 *  A persistent object representing a comment that was made by someone.
 *
 * @author     arrowood
 * @created    June 18, 2001
 */
public class DialogPersistentObject extends PersistentObject {

	private Integer id = null;
	private Integer speakersID = null;
	private Integer conversationID = null;
	private String contents = null;
	private Timestamp timeSpoken = null;


	public DialogPersistentObject() {
	}


	public void setId(Integer id) {
		this.id = id;
		this.markModifiedPersistentState();
	}


	public void setSpeakersID(Integer speakersID) {
		this.speakersID = speakersID;
		this.markModifiedPersistentState();
	}


	public void setConversationID(Integer conversationID) {
		this.conversationID = conversationID;
		this.markModifiedPersistentState();
	}


	public void setContents(String contents) {
		this.contents = contents;
		this.markModifiedPersistentState();
	}


	public void setTimeSpoken(Timestamp timeSpoken) {
		this.timeSpoken = timeSpoken;
		this.markModifiedPersistentState();
	}


	public Integer getId() {
		return this.id;
	}


	public Integer getSpeakersID() {
		return this.speakersID;
	}


	public Integer getConversationID() {
		return this.conversationID;
	}


	public String getContents() {
		return this.contents;
	}


	public Timestamp getTimeSpoken() {
		return this.timeSpoken;
	}

}
