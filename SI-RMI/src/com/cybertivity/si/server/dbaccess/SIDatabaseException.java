/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: SIDatabaseException.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server.dbaccess;

/**
 * @author     arrowood
 * @created    June 6, 2001
 */

public class SIDatabaseException extends Exception {

	public SIDatabaseException() {
		super();
	}


	public SIDatabaseException(String msg) {
		super(msg);
	}
}
