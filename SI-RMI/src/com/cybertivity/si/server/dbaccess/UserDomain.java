/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserDomain.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.cybertivity.si.server.NoSuchUserException;
import com.is.jrf.*;
import com.is.util.sql.*;
import java.util.List;

/**
 *  Description of the Class
 *
 * @author     carrowood
 * @created    May 21, 2001
 */
public class UserDomain extends AbstractDomain {

	public UserDomain() {
	}


	/**
	 *  A specialized query that allows us to search by Username
	 *
	 * @param  s                        The username of the UserPersistentObject
	 *      that we want to find
	 * @return                          A List of Matching Users
	 * @exception  NoSuchUserException  Description of Exception
	 * @exception  SIDatabaseException  Description of Exception
	 */
	public UserPersistentObject findForUserName(String s)
		throws SIDatabaseException, NoSuchUserException {
		UserPersistentObject returnPO = null;
		List users = this.findWhere(
				this.getTableAlias() + ".Username = '" + s + "'");
		if(!users.isEmpty() && users.size() == 1) {
			returnPO = (UserPersistentObject) users.get(0);
		} else if(users.size() > 1) {
			throw new SIDatabaseException("More that one UserPersistentObject was"
					 + " found with the username: " + s);
		} else if(users.isEmpty()) {
			throw new NoSuchUserException("No user found with username: " + s);
		}
		return returnPO;
	}


	protected void setup() {
		//this.setJDBCHelper(JDBCHelperFactory.create());
		this.setJDBCHelperPoolName(Util.JDBC_HELPER_POOLNAME);
		this.setDatabasePolicy(new MySQLDatabasePolicy());
		this.setTableName("Users");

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
				"Username", "getUsername", "setUsername", DEFAULT_TO_NULL,
				ColumnSpec.UNIQUE));

		this.addColumnSpec(
				new StringColumnSpec(
				"FirstName", "getFirstName", "setFirstName", DEFAULT_TO_EMPTY_STRING,
				REQUIRED));

		this.addColumnSpec(
				new StringColumnSpec(
				"LastName", "getLastName", "setLastName", DEFAULT_TO_EMPTY_STRING,
				REQUIRED));

		this.addColumnSpec(
				new StringColumnSpec(
				"Password", "getPassword", "setPassword", DEFAULT_TO_EMPTY_STRING,
				REQUIRED));

		this.addColumnSpec(
				new TimestampColumnSpec(
				"Created", "getCreated", "setCreated", DEFAULT_TO_NOW,
				REQUIRED));

		this.addColumnSpec(
				new TimestampColumnSpec(
				"LastUpdated", "getLastUpdated", "setLastUpdated", DEFAULT_TO_NOW,
				REQUIRED));

	}


	protected PersistentObject newPersistentObject() {
		return new UserPersistentObject();
	}


	protected void preSave(PersistentObject aPO,
			JDBCHelper aJDBCHelper) {
		UserPersistentObject user = (UserPersistentObject) aPO;
		user.setLastUpdated(CURRENT_TIMESTAMP);
		// CURRENT_TIMESTAMP is a Timestamp with a special meaning.
		// The db-specific Date/Time function is used to set this
		// column in the database.
	}

}
