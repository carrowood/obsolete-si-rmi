/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ModelEvent.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

/**
 *  Title: Simulated Intelligence Desc: Event raised by a Model. Copyright:
 *  Copyright (c) 2001 Chris Arrowood Company: <A
 *  HREF="http://www.cybertivity.com">Cybertivity</A>
 *
 * @author     <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood
 *      </A>
 * @created    May 2, 2001
 * @version    $Id: ModelEvent.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */

public class ModelEvent {
	private Object initiator = null;
	private String field = "";
	private Object value = "";


	/**
	 *  Constructor for the ModelEvent object
	 *
	 * @param  initiator  Object that initiated the change
	 * @param  field      The field that has change
	 * @param  value      The new value of the field
	 */
	public ModelEvent(Object initiator, String field, Object value) {
		this.initiator = initiator;
		this.field = field;
		this.value = value;
	}


	/**
	 *  Gets the Initiator attribute of the ModelEvent object
	 *
	 * @return    The Initiator value
	 */
	public Object getInitiator() {
		return initiator;
	}


	/**
	 *  Gets the Field attribute of the ModelEvent object
	 *
	 * @return    The Field value
	 */
	public String getField() {
		return field;
	}


	/**
	 *  Gets the Value attribute of the ModelEvent object
	 *
	 * @return    The Value value
	 */
	public Object getValue() {
		return value;
	}
}

