/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SIPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;
import java.sql.Timestamp;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 3, 2001
 */
public class SIPersistentObject extends PersistentObject {

	private Integer id = null;
	private String firstName = null;
	private String middleName = null;
	private String lastName = null;
	private Timestamp created = null;
	private Timestamp lastUpdated = null;


	/*
	 *  I experienced a lot of grief when I accidently had id above as type String
	 *  while the SIDomain was using a IntegerColumnSpec.  I got the following
	 *  error when I tried to write to the db.
	 *
	 *  2001-06-05 22:04:55,005 [AWT-EventQueue-0] ERROR JRF :: Reflection Error:
	 *  java.lang.NoSuchMethodException in com.is.jrf.AbstractColumnSpec.setValueTo(...)
	 *  Object: com.cybertivity.si.server.dbaccess.SIPersistentObject@59a34
	 *  setter: setId arg class: class java.lang.Integer arg value: 3
	 *  java.lang.NoSuchMethodException
	 */
	public SIPersistentObject() {
	}


	public void setFirstName(String arg) {
		this.firstName = arg;
		this.markModifiedPersistentState();
	}


	public void setMiddleName(String arg) {
		this.middleName = arg;
		this.markModifiedPersistentState();
	}


	public void setLastName(String arg) {
		this.lastName = arg;
		this.markModifiedPersistentState();
	}


	public void setCreated(Timestamp arg) {
		this.created = arg;
		this.markModifiedPersistentState();
	}


	public void setLastUpdated(Timestamp arg) {
		this.lastUpdated = arg;
		this.markModifiedPersistentState();
	}


	public void setId(Integer arg) {
		this.id = arg;
		this.markModifiedPersistentState();
	}

	public String getFirstName() {
		return this.firstName;
	}


	public String getMiddleName() {
		return this.middleName;
	}


	public String getLastName() {
		return this.lastName;
	}


	public Timestamp getCreated() {
		return this.created;
	}


	public Timestamp getLastUpdated() {
		return this.lastUpdated;
	}


	public Integer getId() {
		return this.id;
	}

}
