/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Controller.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;

import java.util.Observable;
import java.util.Observer;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class Controller extends Observable implements Observer {

	/**
	 *  Catches update events from models, views and sub-controllers. These are
	 *  dispatched into the modelEvent () and viewEvent methods.
	 *
	 * @param  observable  The object that changed.
	 * @param  event       The event that occured.
	 */

	public void update(Observable observable, Object event) {
		if(event instanceof ModelEvent) {
			//System.out.println("Controller firing update for a ModelEvent");
			handleModelEvent((ModelEvent) event);
		} else if(event instanceof ViewEvent) {
			ViewEvent viewEvent = (ViewEvent) event;
			//System.out.println("Controller firing update for ViewEvent:" + viewEvent.getField());
			handleViewEvent(viewEvent);
		}
	}


	/**
	 *  Called whenever a model event occurs.
	 *
	 * @param  event  The event that occured in the object we are observing
	 */

	public abstract void handleModelEvent(ModelEvent event);


	/**
	 *  Called whenever a view event occurs.
	 *
	 * @param  event  The event that occured in the object we are observing
	 */

	public abstract void handleViewEvent(ViewEvent event);


	/**
	 *  Fire a controller event. This is the same kind of event as a view event.
	 *  This allows controllers to have sub-controllers to which they listen.
	 *
	 * @param  field  The field that has changed
	 * @param  value  The new value of the field
	 */

	protected void fireEvent(String field, String value) {
		setChanged();
		notifyObservers(new ViewEvent(this, field, value));
	}
}

