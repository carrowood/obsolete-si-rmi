/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserToSiResolutionPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;
import java.sql.Timestamp;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 6, 2001
 */
public class UserToSiResolutionPersistentObject extends PersistentObject {

	private Integer id = null;
	private Integer userId = null;
	private Integer siId = null;


	public UserToSiResolutionPersistentObject() {
	}


	public void setUserId(Integer arg) {
		this.userId = arg;
		this.markModifiedPersistentState();
	}


	public void setSiId(Integer arg) {
		this.siId = arg;
		this.markModifiedPersistentState();
	}


	public void setId(Integer arg) {
		this.id = arg;
		this.markModifiedPersistentState();
	}



	public Integer getUserId() {
		return this.userId;
	}


	public Integer getSiId() {
		return this.siId;
	}


	public Integer getId() {
		return this.id;
	}

}
