/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: NoSuchUserException.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.server;

/**
 *  Desc: Thrown when the user manager is asked to retrieve or modify a user
 *  that does not exist
 * @author     carrowood
 * @created    May 26, 2001
 */
public class NoSuchUserException extends Exception {

	public NoSuchUserException() {
		super();
	}


	public NoSuchUserException(String message) {
		super(message);
	}
}
