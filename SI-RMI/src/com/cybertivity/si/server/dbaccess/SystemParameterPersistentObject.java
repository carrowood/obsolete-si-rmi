/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SystemParameterPersistentObject.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.PersistentObject;

/**
 * @author     arrowood
 * @created    June 21, 2001
 */
public class SystemParameterPersistentObject extends PersistentObject {

	private String name = null;
	private String value = null;
	private String description = null;


	public SystemParameterPersistentObject() {
	}


	public void setName(String name) {
		this.name = name;
		this.markModifiedPersistentState();
	}


	public void setValue(String value) {
		this.value = value;
		this.markModifiedPersistentState();
	}


	public void setDescription(String description) {
		this.description = description;
		this.markModifiedPersistentState();
	}


	public String getName() {
		return this.name;
	}


	public String getValue() {
		return this.value;
	}


	public String getDescription() {
		return this.description;
	}
}
