package com.cybertivity.si.server.dbaccess.unittest;

/**
 * Title:      Similated Intelligence
 * Desc:
 * Copyright:  Copyright (c) 2001
 * Company:    <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version $Id: DbAccessPackageTestSuite.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */


import junit.framework.*;

public class DbAccessPackageTestSuite extends TestCase
{
	public DbAccessPackageTestSuite(String label)
	{
		super(label);
	}

	public static Test suite()
	{
		TestSuite ts = new TestSuite();
								//ts.addTest(ConnectivityTest.suite());

		return ts;
	}

	public static void main(java.lang.String[] args)
	{
		junit.textui.TestRunner.run(suite());
	}
}