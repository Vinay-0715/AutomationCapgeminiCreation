package actions;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class Xmlfile {
	
	@Test
	public void fetchData(XmlTest test)
	{
		String Ename = test.getParameter("ename");
		System.out.println(Ename);
		Reporter.log(Ename,true);
	}

}
