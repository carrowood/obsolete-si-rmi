/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Util.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

import com.is.jrf.*;
import com.is.util.sql.*;

/**
 *  Description of the Class
 *
 * @author     carrowood
 * @created    May 22, 2001
 */
public class Util {

	public static final String JDBC_HELPER_POOLNAME = "si1";

	public static void initializePool(int num) {
		JDBCHelperPool.createPool(
				"si1", // Name of the pool
				JDBCHelperFactory.create(), // or however you create a JDBCHelper
				num // number of instances in the pool.
		);

	}
}
