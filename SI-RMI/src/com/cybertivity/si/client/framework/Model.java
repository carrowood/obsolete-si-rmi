/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: Model.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;
import java.lang.reflect.InvocationTargetException;

import java.util.Observable;
import javax.swing.SwingUtilities;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public abstract class Model extends Observable {
	private ModelEvent modelEvent = null;


	/**
	 *  Fire a model event. Makes sure the model event is fired in the event thread
	 *  so updating any Swing components is thread safe.
	 *
	 * @param  initiator  Object that initiated the change
	 * @param  field      The field that has change
	 * @param  value      The new value of the field
	 */

	protected void fireEvent(Object initiator, String field, Object value) {
		modelEvent = new ModelEvent(initiator, field, value);

		if(SwingUtilities.isEventDispatchThread()) {
			setChanged();
			notifyObservers(modelEvent);
		} else {
			SwingUtilities.invokeLater(new FireThread());
		}
	}


	/**
	 *  Fire a model event with the current object as the initiator.
	 *
	 * @param  field  The field that has change
	 * @param  value  The new value of the field
	 * @see           #fireEvent (Object initiator, String field, Object value).
	 */

	protected void fireEvent(String field, Object value) {
		fireEvent(this, field, value);
	}


	/**
	 *  Like fireEvent, but waits for the message to be handled.
	 *
	 * @param  initiator  Object that initiated the
	 * @param  field      The field that has change
	 * @param  value      The new value of the field
	 */

	protected void waitEvent(Object initiator, String field, Object value) {
		modelEvent = new ModelEvent(initiator, field, value);

		if(SwingUtilities.isEventDispatchThread()) {
			setChanged();
			notifyObservers(modelEvent);
		} else {
			try {
				SwingUtilities.invokeAndWait(new FireThread());
			} catch(InterruptedException ex) {
				// Do nothing
			} catch(InvocationTargetException ex) {
				// Do nothing
			}
		}
	}


	/**
	 *  Description of the Method
	 *
	 * @param  field  The field that has change
	 * @param  value  The new value of the field
	 */
	protected void waitEvent(String field, Object value) {
		waitEvent(this, field, value);
	}


	/**
	 *  Runnable used to pass events to the event dispatch thread. An instance of
	 *  this is passed to SwingUtilities.invokeLater when fireEvent is called from
	 *  some thread other than the event thread.
	 *
	 * @author     arrowood
	 * @created    July 17, 2001
	 */

	private class FireThread implements Runnable {
		/**
		 *  Main processing method for the FireThread object
		 */
		public void run() {
			setChanged();
			notifyObservers(modelEvent);
		}
	}
}
