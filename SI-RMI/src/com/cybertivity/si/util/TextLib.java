/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: TextLib.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.util;

/**
 *  A library of various text hadleing and validaitone methods;
 *
 * @author     arrowood
 * @created    June 2, 2001
 */
public class TextLib {

	/**
	 *  Takes a string and returns it in titlecase . For example, "this string"
	 *  would return "This String" and "box of chocalates" would return
	 *  "Box Of Chocalates".
	 *
	 * @param  arg   String to convert
	 * @param  trim  Whether to trim the string first
	 * @return       The TitleCase value
	 */
	public static String getTitleCase(String arg, boolean trim) {
		if(trim) {
			arg = arg.trim();
		}
		arg = arg.toLowerCase();
		arg = arg.substring(0, 1).toUpperCase() + arg.substring(1).toLowerCase();
		return arg;
	}

	/**
	 *  Same as getTitleCase(String arg, boolean trim) if you passed in FALSE
	 *  for the trim value.
	 *
	 * @param  arg   String to convert
	 * @return       The TitleCase value
	 */
	public static String getTitleCase(String arg) {
		return getTitleCase(arg, false);
	}


	public static boolean validateString(String testString, boolean canBeNull,
			int maxLength, int minLength) {
		boolean isValid = true;
		if(!canBeNull && testString == null) {
			isValid = false;
		}
		if(testString.length() > maxLength) {
			isValid = false;
		}
		if(testString.length() < minLength) {
			isValid = false;
		}
		return isValid;
	}
}
