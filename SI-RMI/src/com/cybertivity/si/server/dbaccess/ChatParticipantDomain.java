package com.cybertivity.si.server.dbaccess;

import com.is.jrf.*;
import com.is.util.sql.*;
import java.util.List;

public class ChatParticipantDomain extends AbstractDomain {

	public ChatParticipantDomain() {
	}

protected void setup() {
		this.setJDBCHelperPoolName(Util.JDBC_HELPER_POOLNAME);
		this.setDatabasePolicy(new MySQLDatabasePolicy());
		this.setTableName("ChatParticipants");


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
				"ReferenceID", "getReferenceId", "setReferenceId", DEFAULT_TO_NULL, REQUIRED
				));

		this.addColumnSpec(
				new BooleanColumnSpec(
				"isSI", "getIsSi", "setIsSi", DEFAULT_TO_TRUE, REQUIRED
				));


	}


	protected PersistentObject newPersistentObject() {
		return new ChatParticipantPersistentObject();
	}

	/**
	 *  A specialized query that allows us to search by isSI and refID
	 *
	 * @param  s                        The username of the UserPersistentObject
	 *      that we want to find
	 * @return                          A List of Matching Users
	 * @exception  NoSuchUserException  Description of Exception
	 * @exception  SIDatabaseException  Description of Exception
	 */
	public ChatParticipantPersistentObject findbyReferenceAndSIType(Integer refId, boolean isSI)
		throws SIDatabaseException {
		ChatParticipantPersistentObject returnPO = null;
		String searchString = this.getTableAlias() + ".ReferenceID = '" + refId + "'";
		List poList = this.findWhere(searchString);
		if(!poList.isEmpty()) {
			for (int i = 0; i < poList.size(); i++) {
				ChatParticipantPersistentObject tempPO = null;
				tempPO = (ChatParticipantPersistentObject) poList.get(i);
				if ((isSI==tempPO.getIsSi().booleanValue())) {
					returnPO = tempPO;
				}
			}
		}
		return returnPO;
	}

}