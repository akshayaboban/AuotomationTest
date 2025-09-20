package pagepackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SantaPage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"launchevent\"]/div/div/div[1]/button/span") WebElement closebtn;
	@FindBy(xpath="//*[@id=\"logo-img\"]") WebElement logo;
	@FindBy(xpath="//*[@id=\"menu-item-1128\"]/a") WebElement course;
	@FindBy(xpath="//*[@id=\"menu-item-53\"]/a") WebElement aboutus;
	@FindBy(xpath="//*[@id=\"menu-item-82\"]/a") WebElement profile;
	@FindBy(xpath="//*[@id=\"menu-item-1797\"]/a") WebElement careers;
	
	public SantaPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void logoPresent()
	{
		closebtn.click();
		logo.isDisplayed();
	}
	public void brokenlink()
	{
		List <WebElement> l=driver.findElements(By.tagName("a"));
		System.out.println(l.size());
	}
	public void findCourse()
	{
		course.click();
	}
	public void profile()
	{
		Actions actions=new Actions(driver);
		actions.moveToElement(aboutus).perform();
		profile.click();
		}
	public void scrolldown()
	{
		Actions act=new Actions(driver);
		act.scrollToElement(careers).perform();
		careers.click();
	}
		
}
