/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SIDomain.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.*;
import com.is.util.sql.*;
import java.util.List;
/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 3, 2001
 */
public class SIDomain extends AbstractDomain {

	public SIDomain() {
	}


	protected void setup() {
		//this.setJDBCHelper(JDBCHelperFactory.create());
		this.setJDBCHelperPoolName("si1");
		this.setDatabasePolicy(new MySQLDatabasePolicy());
		this.setTableName("SIBeings");

		this.addColumnSpec(
				new IntegerColumnSpec(
					"Id",
					"getId",
					"setId",
					ColumnSpec.DEFAULT_TO_NULL,
					ColumnSpec.SEQUENCED_PRIMARY_KEY)
				);

		this.addColumnSpec(
				new StringColumnSpec(
					"FirstName",
					"getFirstName",
					"setFirstName",
					ColumnSpec.DEFAULT_TO_EMPTY_STRING,
					ColumnSpec.REQUIRED)
				);

		this.addColumnSpec(
				new StringColumnSpec(
					"MiddleName",
					"getMiddleName",
					"setMiddleName",
					ColumnSpec.DEFAULT_TO_EMPTY_STRING,
					ColumnSpec.REQUIRED)
				);

		this.addColumnSpec(
				new StringColumnSpec(
					"LastName",
					"getLastName",
					"setLastName",
					ColumnSpec.DEFAULT_TO_EMPTY_STRING,
					ColumnSpec.REQUIRED)
				);

		this.addColumnSpec(
				new TimestampColumnSpec(
					"Created",
					"getCreated",
					"setCreated",
					ColumnSpec.DEFAULT_TO_NOW,
					ColumnSpec.REQUIRED)
				);

		this.addColumnSpec(
				new TimestampColumnSpec(
					"LastUpdated",
					"getLastUpdated",
					"setLastUpdated",
					ColumnSpec.DEFAULT_TO_NOW,
					ColumnSpec.REQUIRED)
				);

	}


	protected PersistentObject newPersistentObject() {
		return new SIPersistentObject();
	}


	protected void preSave(PersistentObject aPO,
			JDBCHelper aJDBCHelper) {
		SIPersistentObject sipo = (SIPersistentObject) aPO;
		sipo.setLastUpdated(CURRENT_TIMESTAMP);
		// CURRENT_TIMESTAMP is a Timestamp with a special meaning.
		// The db-specific Date/Time function is used to set this
		// column in the database.
	}

}
