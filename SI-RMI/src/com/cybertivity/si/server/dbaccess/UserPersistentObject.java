/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;
import java.sql.Timestamp;

/**
 *  Description of the Class
 *
 * @author     carrowood
 * @created    May 19, 2001
 */
public class UserPersistentObject extends PersistentObject {

	private Integer id = null;
	private String username = null;
	private String firstName = null;
	private String lastName = null;
	private String password = null;
	private Timestamp created = null;
	private Timestamp lastUpdated = null;


	public void setUsername(String v) {
		username = v;
		this.markModifiedPersistentState();
	}


	public void setFirstName(String v) {
		firstName = v;
		this.markModifiedPersistentState();
	}


	public void setLastName(String v) {
		lastName = v;
		this.markModifiedPersistentState();
	}


	public void setPassword(String v) {
		password = v;
		this.markModifiedPersistentState();
	}


	public void setLastUpdated(Timestamp ts) {
		created = ts;
		this.markModifiedPersistentState();
	}


	public void setCreated(Timestamp ts) {
		lastUpdated = ts;
		this.markModifiedPersistentState();
	}


	public void setId(Integer v) {
		id = v;
		this.markModifiedPersistentState();
	}


	public String getUsername() {
		return username;
	}


	public String getFirstName() {
		return firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public String getPassword() {
		return password;
	}


	public Timestamp getLastUpdated() {
		return lastUpdated;
	}


	public Timestamp getCreated() {
		return created;
	}


	public Integer getId() {
		return this.id;
	}

}

