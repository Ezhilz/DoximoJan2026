package test.doximo;

import org.junit.Assert;
import org.testng.annotations.Test;

public class Asser1 {

	@Test(groups="smoke")
	public void tc1() {
		Assert.assertTrue(false);
		System.out.println("Testcase 1");
	}
	
	@Test(dependsOnGroups= "smoke",alwaysRun=true)
	public void tc2() {
		System.out.println("Testcase 2");
			
	}
	@Test(groups="smoke")
	public void tc3() {
		System.out.println("Testcase 3");
	}
	
}
