/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: View.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

import java.awt.Component;
import java.util.Observable;
import java.util.Observer;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class View extends Observable implements Observer {

	/**
	 *  This method is called whenever the observed object is changed. An
	 *  application calls an Observable object's notifyObservers method to have all
	 *  the object's observers notified of the change.
	 *
	 * @param  observable  The object that changed.
	 * @param  arg         Description of Parameter
	 */

	public void update(Observable observable, Object arg) {
		if(arg instanceof ModelEvent) {
			handleModelEvent((ModelEvent) arg);
		}
	}


	/**
	 *  Fire a view event.
	 *
	 * @param  event  The event that occured.
	 */

	protected void fireEvent(String event) {
		fireEvent(event, null);
	}


	/**
	 *  Fire a view event. It is assumed that view events are always fired from the
	 *  event dispatch thread. This method makes no check for this. Things may go
	 *  horribly wrong if this is called from a different thread.
	 *
	 * @param  field  The field that has changed
	 * @param  value  The new value of the field
	 */

	protected void fireEvent(String field, Object value) {
		//System.out.println("View: Notifying Observers about event - " + field);
		setChanged();
		notifyObservers(new ViewEvent(this, field, value));
	}


	/**
	 * @param  event  The event that occured
	 */
	protected abstract void handleModelEvent(ModelEvent event);


	protected abstract void cleanUp();

}

