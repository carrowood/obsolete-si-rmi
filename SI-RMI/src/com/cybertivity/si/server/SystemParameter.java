/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SystemParameter.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server;

import com.cybertivity.si.server.dbaccess.SIDatabaseException;
import com.cybertivity.si.server.dbaccess.SystemParameterDomain;
import com.cybertivity.si.server.dbaccess.SystemParameterPersistentObject;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 21, 2001
 */
public class SystemParameter {

	public static String get(String name)	throws SIDatabaseException {
		SystemParameterPersistentObject found = new SystemParameterDomain().findForName(name);
		return found.getValue();
	}

}
