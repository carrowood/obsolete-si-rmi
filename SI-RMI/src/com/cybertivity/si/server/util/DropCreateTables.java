/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: DropCreateTables.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.util;
import com.cybertivity.si.server.dbaccess.ChatParticipantDomain;
import com.cybertivity.si.server.dbaccess.ConversationDomain;
import com.cybertivity.si.server.dbaccess.DialogDomain;
import com.cybertivity.si.server.dbaccess.SIDomain;
import com.cybertivity.si.server.dbaccess.SystemParameterDomain;
import com.cybertivity.si.server.dbaccess.SystemParameterPersistentObject;
import com.cybertivity.si.server.dbaccess.UserDomain;
import com.cybertivity.si.server.dbaccess.UserToSIResolutionDomain;
import com.cybertivity.si.server.dbaccess.Util;
import com.is.jrf.*;
import com.is.util.sql.*;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 3, 2001
 */
public class DropCreateTables {

	private Set tables = new HashSet();
	private final String[] defaultParameterNames =
			{
			"PoolSizeSI1", //0
	"ServerSleepTime", //1
	"RMIRegistryPort", //2
	"FullyQualifiedServerName"//3
	};
	private final String[] defaultParameterValues =
			{
			"5", //0
	"20", //1
	"1099", //2
	"cybertivity.myip.org"//3
	};
	private final String[] defaultParameterDescriptions =
			{
			"The size of the pool of JDBC Helpers that is created for pool SI1", //0
	"Number of ms server sleeps while listening for connections", //1
	"The port that the JNI Registry runs on for the client to connect to", //2
	"The fully qualified name of the server."//3
	};


	public DropCreateTables() {
		tables.add(new SIDomain());
		tables.add(new UserDomain());
		tables.add(new UserToSIResolutionDomain());
		tables.add(new DialogDomain());
		tables.add(new SystemParameterDomain());
		tables.add(new ConversationDomain());
		tables.add(new ChatParticipantDomain());

	}


	private void init() {
		//get db connections ready
		try {
			Util.initializePool(5);
		} catch(Exception ex) {
			System.err.println("Table creation process failed: " + ex.getMessage());
			System.exit(1);
		}
	}


	private void dropTables() {
		System.out.println("\n\nReady to DROP " + tables.size() + " tables.");
		System.out.println("-----------------------------------------------");
		Iterator iter = tables.iterator();
		while(iter.hasNext()) {
			AbstractDomain thisAbstractDomain = (AbstractDomain) iter.next();
			dropSingleTable(thisAbstractDomain);
		}
	}


	private void createTables() {
		System.out.println("\n\nReady to CREATE " + tables.size() + " tables.");
		System.out.println("-----------------------------------------------");
		Iterator iter = tables.iterator();
		while(iter.hasNext()) {
			AbstractDomain thisAbstractDomain = (AbstractDomain) iter.next();
			createSingleTable(thisAbstractDomain);
		}
		insertAllDefaultSystemParameters();
	}


	private void createSingleTable(AbstractDomain thisAbstractDomain) {
		try {
			thisAbstractDomain.createTable();
			System.out.println("--Table " + thisAbstractDomain.getTableName() + ": Created!");
		} catch(Exception ex) {
			System.err.println("--Table "
					 + thisAbstractDomain.getTableName() + ": FAILED! Error was: "
					 + ex.getMessage());
		}

	}


	private void dropSingleTable(AbstractDomain thisAbstractDomain) {
		try {
			thisAbstractDomain.dropTable(false);
			System.out.println("--Table " + thisAbstractDomain.getTableName() + ": Dropped!");
		} catch(Exception ex) {
			System.err.println("--Table "
					 + thisAbstractDomain.getTableName() + ": FAILED! Error was: "
					 + ex.getMessage());
		}

	}


	private void insertAllDefaultSystemParameters() {
		System.out.println("\n\nReady to add default System Parameters.");
		System.out.println("-----------------------------------------------");
		SystemParameterDomain domain = new SystemParameterDomain();
		domain.setReturnSavedObject(false);
		for(int i = 0; i < defaultParameterNames.length; i++) {
			insertSystemParameter(domain, defaultParameterNames[i], defaultParameterValues[i], defaultParameterDescriptions[i]);
		}
	}


	private void insertSystemParameter(SystemParameterDomain domain, String name, String value, String desc) {
		try {
			SystemParameterPersistentObject po = new SystemParameterPersistentObject();
			po.setName(name);
			po.setValue(value);
			po.setDescription(desc);
			SystemParameterPersistentObject savedPo = (SystemParameterPersistentObject) domain.save(po);
			System.out.println("--System Parameter added: " + name + "=" + value);
		} catch(Exception ex) {
			System.err.println("--System Parameter FAILED!"
					 + name + ":  Error was: "
					 + ex.getMessage());
		}
	}


	public static void main(String[] args) {
		DropCreateTables dropCreateTables1 = new DropCreateTables();
		dropCreateTables1.init();
		if(args.length == 0) {
			//no args given - only create tables
			dropCreateTables1.createTables();
		} else {
			//args specified - figure out what user wants
			boolean drop = false;
			boolean droponly = false;
			for(int i = 0; i < args.length; i++) {
				if(args[i].equalsIgnoreCase("-drop")) {
					drop = true;
				} else if(args[i].equalsIgnoreCase("-droponly")) {
					droponly = true;
				}
			}
			//notice that if user specifies both options, droponly will be done.
			if(droponly) {
				dropCreateTables1.dropTables();
			} else if(drop) {
				dropCreateTables1.dropTables();
				dropCreateTables1.createTables();
			}
		}
	}
}
