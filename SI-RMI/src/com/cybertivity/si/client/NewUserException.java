/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: NewUserException.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;

/**
 *  This exception is thhrown when we can not create a new user account due to
 *  a problem with the data the user has entered.
 *
 * @author     carrowood
 * @created    May 22, 2001
 */
public class NewUserException extends Exception{

	public NewUserException() {
		 super();
	}

		public NewUserException(String message) {
				super(message);
		}
}
