package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseClass;

public class TestaSanta extends BaseClass{
	@Test(priority=1)
	public void testlogoPresent()
	{
		ob.logoPresent();
	}
	@Test(priority=2)
	public void testbrokenlink()
	{
		ob.brokenlink();
	}
	@Test(priority=3)
	public void testCourse()
	{
		ob.findCourse();
		
	}
	@Test(priority=6)
	public void newTab()
	{
		driver.switchTo().window(driver.getWindowHandle()).navigate().to("TAB");
		System.out.println(driver.getTitle());
		driver.navigate().back();
	}
	@Test(priority=4)
	public void profileTest()
	{
		ob.profile();
	}
	@Test(priority=5)
	public void scrollTest()
	{
		ob.scrolldown();
	}
	

}
