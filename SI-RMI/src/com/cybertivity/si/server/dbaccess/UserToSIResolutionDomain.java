/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: UserToSIResolutionDomain.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.*;
import java.util.List;

/**
 * @author     arrowood
 * @created    June 6, 2001
 */

public class UserToSIResolutionDomain extends AbstractDomain {

	public UserToSIResolutionDomain() {
	}

	//specialized query
	public List findForUserID(int i) {
		return this.findWhere(
				this.getTableAlias() + ".UserId = '" + i + "'");
	}


	protected void setup() {
		this.setJDBCHelperPoolName(Util.JDBC_HELPER_POOLNAME);
		this.setDatabasePolicy(new MySQLDatabasePolicy());
		this.setTableName("UserToSIResolution");

		this.addColumnSpec(
				new IntegerColumnSpec(
				"Id",
				"getId",
				"setId",
				ColumnSpec.DEFAULT_TO_NULL,
				ColumnSpec.SEQUENCED_PRIMARY_KEY)
				);

		this.addColumnSpec(
				new IntegerColumnSpec(
				"UserId",
				"getUserId",
				"setUserId",
				ColumnSpec.DEFAULT_TO_NULL,
				ColumnSpec.REQUIRED)
				);

		this.addColumnSpec(
				new IntegerColumnSpec(
				"SiId",
				"getSiId",
				"setSiId",
				ColumnSpec.DEFAULT_TO_NULL,
				ColumnSpec.REQUIRED)
				);

	}


	protected PersistentObject newPersistentObject() {
		return new UserToSiResolutionPersistentObject();
	}
}
