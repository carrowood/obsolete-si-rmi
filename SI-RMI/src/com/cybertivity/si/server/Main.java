/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Main.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server;

import com.cybertivity.si.client.MainController;
import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.dbaccess.Util;
import com.cybertivity.si.server.rmi.UserManager;
import com.is.jrf.JDBCHelperFactory;
import com.is.util.sql.JDBCHelperPool;
import java.rmi.AlreadyBoundException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 *  This is where the server side code starts.
 *
 * @author     carrowood
 * @created    May 21, 2001
 */
public class Main {
	public Main() {
	}


	public static void main(String args[]) {
		//get db connections ready
		try {
			initializePool();
		} catch(Exception ex) {
			System.err.println("Exception encountered during pool initialization: " + ex.getMessage());
			System.exit(1);
		}

		//start rmi and register remotes
		try {
			/*
			 *  If we dont set this system property then although the JNI service is
			 *  running on a qualified hots, the embedded hostname may be the local
			 *  unqualified host name or ip (192.168.0.1).
			 *  http://java.sun.com/products/jdk/1.2/docs/guide/rmi/faq.html#domain
			 */
			System.setProperty("java.rmi.server.hostname", SystemParameter.get("FullyQualifiedServerName"));
			Registry localRegistry = LocateRegistry.createRegistry(Integer.parseInt(SystemParameter.get("RMIRegistryPort")));

			//create UserManager
			UserManager userManager = new UserManager();
			localRegistry.bind(UserManager.JNI_NAME, userManager);
			System.out.println("JNI Registration: UserManager");
		} catch(RemoteException e) {
			System.out.println("A RemoteException was encountered; Exiting...");
			System.out.println(e.getMessage());
			System.exit(1);
		} catch(AlreadyBoundException e) {
			System.out.println("An AlreadyBoundException was encountered; Exiting...");
			System.out.println(e.getMessage());
			System.exit(1);
		} catch(SIDatabaseException e) {
			System.out.println("A SIDatabaseException was encountered; Exiting...");
			System.out.println(e.getMessage());
			System.exit(1);
		}
		int sleeptime = 20;
		try {
			sleeptime = Integer.parseInt(SystemParameter.get("ServerSleepTime"));
		}catch(SIDatabaseException ex) {
			//doesnt matter since we gave it a default value above.
		}
		try {
			while(true) {
				Thread.sleep(sleeptime);
			}
		} catch(InterruptedException ex) {
			//hmmm; does this matter?
		}

	}


	private static void initializePool()
		throws Exception {
		int poolsize = 20;
		try {
			poolsize = Integer.parseInt(SystemParameter.get("PoolSizeSI1"));
		} catch(SIDatabaseException ex) {
			//doesnt matter since we gave it a default value above.
		}
		Util.initializePool(poolsize);
	}

}
