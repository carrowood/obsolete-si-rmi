/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SystemParameterDomain.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.*;
import java.util.List;

/**
 *  System Parameters. Note that this class extends AbstractStaticDomain instead
 *  of AbstractDomain. This makes it cached.
 *
 * @author     arrowood
 * @created    June 21, 2001
 */
public class SystemParameterDomain extends AbstractStaticDomain {

	public SystemParameterDomain() {
	}


	public SystemParameterPersistentObject findForName(String s)
		throws SIDatabaseException {
		SystemParameterPersistentObject returnPO = null;
		List found = this.findWhere(
				this.getTableAlias() + ".Name = '" + s + "'");
		if(!found.isEmpty() && found.size() == 1) {
			returnPO = (SystemParameterPersistentObject) found.get(0);
		} else if(found.isEmpty() ){
			throw new java.lang.RuntimeException("Specified System Parameter was not found: " + s);
		} else if(found.size() >1){
			throw new java.lang.RuntimeException("Specified System Parameter was found more than once: " + s);
		}
		return returnPO;
	}


	protected void setup() {
		//this.setJDBCHelper(JDBCHelperFactory.create());
		this.setJDBCHelperPoolName(Util.JDBC_HELPER_POOLNAME);
		this.setDatabasePolicy(new MySQLDatabasePolicy());
		this.setTableName("SystemParameters");

		this.addColumnSpec(
				new StringColumnSpec(
				"Name",
				"getName",
				"setName",
				ColumnSpec.DEFAULT_TO_EMPTY_STRING,
				ColumnSpec.NATURAL_PRIMARY_KEY)
				);

		this.addColumnSpec(
				new StringColumnSpec(
				"Value", "getValue", "setValue", DEFAULT_TO_EMPTY_STRING,
				REQUIRED));

		this.addColumnSpec(
				new StringColumnSpec(
				"Description", "getDescription", "setDescription", DEFAULT_TO_EMPTY_STRING,
				REQUIRED));

	}


	protected PersistentObject newPersistentObject() {
		return new SystemParameterPersistentObject();
	}

}
