/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ConversationPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;
import java.sql.Timestamp;

/**
 *  Persitent Obect of the table that contains the details of a conversation.
 *
 * @author     arrowood
 * @created    June 18, 2001
 */
public class ConversationPersistentObject extends PersistentObject {

	private Integer id = null;
	private Integer initiator = null;
	private Timestamp created = null;
	private Timestamp lastUpdated = null;


	public ConversationPersistentObject() {
	}


	public void setId(Integer id) {
		this.id = id;
		this.markModifiedPersistentState();
	}


	public void setCreated(Timestamp created) {
		this.created = created;
		this.markModifiedPersistentState();
	}


	public void setLastUpdated(Timestamp lastUpdated) {
		this.lastUpdated = lastUpdated;
		this.markModifiedPersistentState();
	}


	public void setInitiator(Integer initiator) {
		this.initiator = initiator;
		this.markModifiedPersistentState();
	}


	public Integer getId() {
		return this.id;
	}


	public Timestamp getCreated() {
		return this.created;
	}


	public Timestamp getLastUpdated() {
		return this.lastUpdated;
	}


	public Integer getInitiator() {
		return this.initiator;
	}

}
