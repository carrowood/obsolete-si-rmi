/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatParticipantPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;

/**
 *  Persistent Object for a ChatParticipant.  A ChatParticipant is actually just
 *  a reference back to either an SI or an User.
 *
 * @author     arrowood
 * @created    June 18, 2001
 */
public class ChatParticipantPersistentObject extends PersistentObject {

	private Integer id = null;
	private Integer referenceId = null;
	private Boolean isSi = null;

	public ChatParticipantPersistentObject() {
	}

	public void setId(Integer id) {
		this.id = id;
		this.markModifiedPersistentState();
	}


	public void setReferenceId(Integer referenceId) {
		this.referenceId = referenceId;
		this.markModifiedPersistentState();
	}


	public void setIsSi(Boolean isSi) {
		this.isSi = isSi;
		this.markModifiedPersistentState();
	}


	public Integer getId() {
		return this.id;
	}


	public Integer getReferenceId() {
		return this.referenceId;
	}


	public Boolean getIsSi() {
		return this.isSi;
	}
}
