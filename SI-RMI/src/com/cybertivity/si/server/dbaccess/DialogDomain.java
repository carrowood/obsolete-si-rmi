/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: DialogDomain.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.*;

/**
 * @author     arrowood
 * @created    June 18, 2001
 */
public class DialogDomain extends AbstractDomain {

	public DialogDomain() {
	}


	protected void setup() {
		this.setJDBCHelperPoolName(Util.JDBC_HELPER_POOLNAME);
		this.setDatabasePolicy(new MySQLDatabasePolicy());
		this.setTableName("DialogEntries");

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
				"speaker", "getSpeakersID", "setSpeakersID", DEFAULT_TO_NULL,
				REQUIRED));

		this.addColumnSpec(
				new IntegerColumnSpec(
				"ConversationID", "getConversationID", "setConversationID", DEFAULT_TO_NULL,
				REQUIRED));

		this.addColumnSpec(
				new StringColumnSpec(
				"contents", "getContents", "setContents", DEFAULT_TO_EMPTY_STRING,
				REQUIRED));

		this.addColumnSpec(
				new TimestampColumnSpec(
				"timeSpoken", "getTimeSpoken", "setTimeSpoken", DEFAULT_TO_NOW,
				REQUIRED));

	}


	protected PersistentObject newPersistentObject() {
		return new DialogPersistentObject();
	}

}
