/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ViewEvent.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

/**
 *  Title: Simulated Intelligence Desc: Event raised by a View. Copyright:
 *  Copyright (c) 2001 Chris Arrowood Company: <A
 *  HREF="http://www.cybertivity.com">Cybertivity</A>
 *
 * @author     <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood
 *      </A>
 * @created    May 2, 2001
 * @version    $Id: ViewEvent.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */

public class ViewEvent {
	private Object initiator = null;
	private String field = "";
	private Object value = "";


	/**
	 *  Constructor for the ViewEvent object
	 *
	 * @param  initiator  Object that initiated the change
	 * @param  field      The field that has change
	 * @param  value      The new value of the field
	 */
	public ViewEvent(Object initiator, String field, Object value) {
		this.initiator = initiator;
		this.field = field;
		this.value = value;
	}


	/**
	 *  Gets the Initiator attribute of the ViewEvent object
	 *
	 * @return    The Initiator value
	 */
	public Object getInitiator() {
		return initiator;
	}


	/**
	 *  Gets the field attribute of the ViewEvent object
	 *
	 * @return    The field that is being changed
	 */
	public String getField() {
		return field;
	}


	/**
	 *  Gets the value attribute of the ViewEvent object
	 *
	 * @return    The new value pf the changed field
	 */
	public Object getValue() {
		return value;
	}
}

