/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: NewSIException.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;

/**
 *  This exception is thrown when we can not create a new SI person due to a
 *  problem with the data the user has entered.
 *
 * @author     carrowood
 * @created    June 2, 2001
 */
public class NewSIException extends Exception {

	public NewSIException() {
		super();
	}


	public NewSIException(String message) {
		super(message);
	}
}
