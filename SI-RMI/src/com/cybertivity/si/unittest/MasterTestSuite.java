package com.cybertivity.si.unittest;

/**
 * Title:      Similated Intelligence
 * Desc:       overall test suite for entire package
 * Copyright:  Copyright (c) 2001
 * Company:    <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version $Id: MasterTestSuite.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */

import junit.framework.*;
import com.cybertivity.si.server.dbaccess.unittest.*;

public class MasterTestSuite extends TestCase
{
	public MasterTestSuite(String label)
	{
		super(label);
	}

	public static Test suite()
	{
		TestSuite ts = new TestSuite();
		ts.addTest(DbAccessPackageTestSuite.suite());

		return ts;
	}

	public static void main(java.lang.String[] args)
	{
		junit.textui.TestRunner.run(suite());
	}
}
