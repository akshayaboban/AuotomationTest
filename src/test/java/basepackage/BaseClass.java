package basepackage;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepackage.SantaPage;

public class BaseClass {
	public static ChromeDriver driver;
	public static SantaPage ob;
	@BeforeTest
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://santamonicaedu.in/");
	}
	@BeforeMethod
	public void methods()
	{
		ob=new SantaPage(driver);
	}

}
